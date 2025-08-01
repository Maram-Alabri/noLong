public class noLong {
    public List<String> noLong(List<String> strings) {
        List<String> result = new ArrayList<>();

        for (String str : strings) {
            if (str.length() < 4) {
                result.add(str);
            }
        }

        return result;
    }

}
