import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Stack;

public class HtmlAnalyzer {
    public static void main(String[] args) {

        if(args.length == 0) {
            System.out.println("URL connection error");
            return;
        }

        String urlString = args[0];

        int depth = 0;
        int maxDepth = -1;
        String deepestText = null;

        Stack<String> stack = new Stack<>();

        try {
            URL url = new URL(urlString);
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(url.openStream())
            );

            String line;

            while((line = reader.readLine()) != null) {
                line = line.trim();

                if(line.isEmpty()) {
                    continue;
                }

                if(line.startsWith("</") && line.endsWith(">")) {

                    if(stack.isEmpty()) {
                        System.out.println("malformed HTML");
                        return;
                    }

                    String tag = line.substring(2, line.length() - 1);

                    if(!stack.peek().equals(tag)) {
                        System.out.println("malformed HTML");
                        return;
                    }

                    stack.pop();
                    depth--;

                    if(depth < 0) {
                        System.out.println("malformed HTML");
                        return;
                    } 
                }
                
                else if(line.startsWith("<") && !line.startsWith("</") && line.endsWith(">")) {

                    String tag = line.substring(1, line.length() - 1);
                    stack.push(tag);
                    depth++;
                }

                else {
                    if(depth > maxDepth) {
                        maxDepth = depth;
                        deepestText = line;
                    }
                }
            }

            reader.close();

            if(!stack.isEmpty()) {
                System.out.println("malformed HTML");
                return;
            }

            if(deepestText != null) {
                System.out.println(deepestText);
            }
        } catch(Exception e) {
            System.out.println("URL connection error");
        }
    }
}