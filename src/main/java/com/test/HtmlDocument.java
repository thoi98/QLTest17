package com.test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;
import lombok.Getter;

public class HtmlDocument {
    public static List<Element> parse(String string) {
        List<Element> html = new ArrayList<>();
        Stack<Element> openElements = new Stack<>();

        List<String> tokens = tokenize(string);

        for (String token : tokens) {
            boolean isStartTag = token.startsWith("<") && !token.replaceAll("<\\s+/", "</").startsWith("</");
            boolean isEndTag = token.replaceAll("<\\s+/", "</").startsWith("</") || token.replaceAll("<\\s+!", "<!").startsWith("<!") || token
                    .replaceAll("/\\s+>", "/>").endsWith("/>");

            if (isStartTag) {
                openElements.add(new Element(token));
            }
            if (isEndTag) {
                if (openElements.isEmpty()) {
                    throw new RuntimeException("Invalid HTML");
                }
                Element start = openElements.pop();
                if (!start.getTag().equals(new Element(token).getTag())) {
                    throw new RuntimeException("Invalid HTML");
                }
                (openElements.isEmpty() ? html : openElements.peek().getChildren()).add(start);
            }

            if (!isStartTag && !isEndTag) {
                if (openElements.isEmpty()) {
                    if (StringUtils.isNotBlank(token)) {
                        throw new RuntimeException("Invalid HTML");
                    }
                } else {
                    openElements.peek().text += token;
                }
            }
        }
        return html;
    }

    private static List<String> tokenize(String string) {
        List<String> tokens = new ArrayList<>();
        StringBuilder token = new StringBuilder();

        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '<') {
                tokens.add(token.toString());
                token.setLength(0);
                token.append(c);
            } else if (c == '>') {
                token.append(c);
                tokens.add(token.toString().trim());
                token.setLength(0);
            } else {
                token.append(c);
            }
        }

        return tokens;
    }

    @Getter
    public static class Element {
        private String tag;

        private Map<String, String> attributes;

        private List<Element> children;

        private String text = "";

        private Element(String string) {
            string = string.replaceAll("<\\s+/", "").replaceAll("/\\s+>", "").trim();
            this.attributes = new HashMap<>();
            this.children = new ArrayList<>();

            Pattern pattern = Pattern.compile("(\\w+)(?:\\s*=\\s*(?:\"([^\"]*)\"|'([^']*)'|([^\\s>]+)))?");
            Matcher matcher = pattern.matcher(string);

            while (matcher.find()) {
                String attr = matcher.group(1);
                String value = matcher.group(2) != null ? matcher.group(2) : matcher.group(3) != null ? matcher.group(3) : matcher.group(4);
                if (StringUtils.isBlank(this.tag)) {
                    this.tag = attr;
                    continue;
                }
                attributes.put(attr, value);
            }
        }
    }
}
