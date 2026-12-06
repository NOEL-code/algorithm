// 원본: python/pratice.py
import java.io.*;
import java.util.*;

class PracticeCrawler {
    static final Input in = new Input();
    static final StringBuilder out = new StringBuilder();

    public static void main(String[] args) throws Exception {
        solve();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write(out.toString());
        writer.flush();
    }

    static void println(Object value) {
        out.append(value).append('\n');
    }

    static class Input {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokens;

        String next() throws IOException {
            while (tokens == null || !tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) return null;
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        String line() throws IOException {
            tokens = null;
            return reader.readLine();
        }
    }

    static void solve() throws Exception {
        java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
        for (int page = 1; page < 200; page++) {
            Thread.sleep(1000);
            String url =
                    "https://solved.ac/api/v3/ranking/in_organization?organizationId=425&page="
                            + page;
            out.append('\n').append(url).append("\n\n");
            java.net.http.HttpRequest request =
                    java.net.http.HttpRequest.newBuilder(java.net.URI.create(url)).GET().build();
            java.net.http.HttpResponse<String> response =
                    client.send(
                            request,
                            java.net.http.HttpResponse.BodyHandlers.ofString(
                                    java.nio.charset.StandardCharsets.UTF_8));
            if (response.statusCode() != 200) {
                println(response.statusCode());
                break;
            }
            Object parsed = new Json(response.body()).parse();
            Map<?, ?> data = (Map<?, ?>) parsed;
            List<?> items = (List<?>) data.get("items");
            if (items.isEmpty()) break;
            for (Object item : items) {
                Map<?, ?> user = (Map<?, ?>) item;
                int tier = ((Number) user.get("tier")).intValue();
                println(
                        whatIsTier(tier)
                                + " 	 "
                                + user.get("handle")
                                + " 	 "
                                + user.get("solvedCount")
                                + "개 solved");
            }
        }
    }

    static String whatIsTier(int n) {
        String[] colors = {"🥉 ", "🥈 ", "🥇 ", "💠 ", "💎 ", "❤️‍🔥 ", "👑 "};
        int group = Math.floorDiv(n - 1, 5);
        return (group >= 0 && group < colors.length ? colors[group] : "🆇 ")
                + (5 - Math.floorMod(n - 1, 5));
    }

    // 외부 JSON 라이브러리 없이 API 응답의 객체/배열/문자열/숫자를 파싱합니다.
    static class Json {
        final String text;
        int pos;

        Json(String text) {
            this.text = text;
        }

        void space() {
            while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) pos++;
        }

        Object parse() {
            space();
            char c = text.charAt(pos);
            if (c == '{') {
                pos++;
                Map<String, Object> map = new LinkedHashMap<>();
                space();
                if (text.charAt(pos) == '}') {
                    pos++;
                    return map;
                }
                while (true) {
                    space();
                    String key = string();
                    space();
                    expect(':');
                    map.put(key, parse());
                    space();
                    char end = text.charAt(pos++);
                    if (end == '}') return map;
                    if (end != ',') throw new IllegalArgumentException("JSON 객체 오류");
                }
            }
            if (c == '[') {
                pos++;
                List<Object> list = new ArrayList<>();
                space();
                if (text.charAt(pos) == ']') {
                    pos++;
                    return list;
                }
                while (true) {
                    list.add(parse());
                    space();
                    char end = text.charAt(pos++);
                    if (end == ']') return list;
                    if (end != ',') throw new IllegalArgumentException("JSON 배열 오류");
                }
            }
            if (c == '"') return string();
            if (text.startsWith("true", pos)) {
                pos += 4;
                return true;
            }
            if (text.startsWith("false", pos)) {
                pos += 5;
                return false;
            }
            if (text.startsWith("null", pos)) {
                pos += 4;
                return null;
            }
            int start = pos;
            while (pos < text.length() && "-+0123456789.eE".indexOf(text.charAt(pos)) >= 0) pos++;
            String number = text.substring(start, pos);
            if (number.contains(".") || number.contains("e") || number.contains("E"))
                return Double.valueOf(number);
            return Long.valueOf(number);
        }

        void expect(char c) {
            if (text.charAt(pos++) != c) throw new IllegalArgumentException("JSON 구문 오류");
        }

        String string() {
            expect('"');
            StringBuilder result = new StringBuilder();
            while (pos < text.length()) {
                char c = text.charAt(pos++);
                if (c == '"') return result.toString();
                if (c == '\\') {
                    char escape = text.charAt(pos++);
                    switch (escape) {
                        case '"':
                            result.append('"');
                            break;
                        case '\\':
                            result.append('\\');
                            break;
                        case '/':
                            result.append('/');
                            break;
                        case 'b':
                            result.append('\b');
                            break;
                        case 'f':
                            result.append('\f');
                            break;
                        case 'n':
                            result.append('\n');
                            break;
                        case 'r':
                            result.append('\r');
                            break;
                        case 't':
                            result.append('\t');
                            break;
                        case 'u':
                            result.append(
                                    (char) Integer.parseInt(text.substring(pos, pos + 4), 16));
                            pos += 4;
                            break;
                        default:
                            throw new IllegalArgumentException("JSON 이스케이프 오류");
                    }
                } else result.append(c);
            }
            throw new IllegalArgumentException("종료되지 않은 JSON 문자열");
        }
    }
}
