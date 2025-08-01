public class noZ {
    public List<String> noZ(List<String> strings) {
        List<String> result = new ArrayList<>();

        for (String str : strings) {
            if (!str.contains("z")) {
                result.add(str);
            }
        }

        return result;
    }

}
