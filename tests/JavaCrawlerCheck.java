import java.util.List;
import java.util.Map;

class JavaCrawlerCheck {
    public static void main(String[] args) {
        check("🥉 5".equals(PracticeCrawler.whatIsTier(1)), "tier 1");
        check("🥉 1".equals(PracticeCrawler.whatIsTier(5)), "tier 5");
        check("🥈 5".equals(PracticeCrawler.whatIsTier(6)), "tier 6");
        check("🆇 1".equals(PracticeCrawler.whatIsTier(0)), "unrated tier");
        String json =
                "{\"items\":[{\"handle\":\"한글\\u0041\",\"tier\":6,\"solvedCount\":123,\"bio\":\"quote\\\""
                    + " and slash\\\\ and line\\n"
                    + "\"}],"
                    + "\"empty\":[],\"object\":{},\"ok\":true,\"no\":false,\"none\":null,\"num\":1.5}";
        Map<?, ?> data = (Map<?, ?>) new PracticeCrawler.Json(json).parse();
        List<?> items = (List<?>) data.get("items");
        Map<?, ?> user = (Map<?, ?>) items.get(0);
        check("한글A".equals(user.get("handle")), "unicode decoding");
        check(((Number) user.get("tier")).intValue() == 6, "integer parsing");
        check(((Number) user.get("solvedCount")).longValue() == 123, "solved count");
        check("quote\" and slash\\ and line\n".equals(user.get("bio")), "JSON escapes");
        check(((List<?>) data.get("empty")).isEmpty(), "empty array");
        check(((Map<?, ?>) data.get("object")).isEmpty(), "empty object");
        check(Boolean.TRUE.equals(data.get("ok")), "true");
        check(Boolean.FALSE.equals(data.get("no")), "false");
        check(data.get("none") == null, "null");
        check(((Number) data.get("num")).doubleValue() == 1.5, "decimal");
    }

    static void check(boolean condition, String label) {
        if (!condition) throw new AssertionError(label);
    }
}
