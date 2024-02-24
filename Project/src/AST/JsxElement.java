package AST;

import java.util.List;

public class JsxElement extends Statement{
    String tagName;
    String content;
    List<ParameterHtml> parameterHtmls;
    List<Parameter> parameters;
    List<JsxElement> children;
    List<JsxAttribute> attributes;
    List<JsxConditionalElement> jsxConditionalElements;

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<ParameterHtml> getParameterHtmls() {
        return parameterHtmls;
    }

    public void setParameterHtmls(List<ParameterHtml> parameterHtmls) {
        this.parameterHtmls = parameterHtmls;
    }

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void setParameters(List<Parameter> parameters) {
        this.parameters = parameters;
    }

    public List<JsxElement> getChildren() {
        return children;
    }

    public void setChildren(List<JsxElement> children) {
        this.children = children;
    }

    public List<JsxAttribute> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<JsxAttribute> attributes) {
        this.attributes = attributes;
    }

    public List<JsxConditionalElement> getJsxConditionalElements() {
        return jsxConditionalElements;
    }

    public void setJsxConditionalElements(List<JsxConditionalElement> jsxConditionalElements) {
        this.jsxConditionalElements = jsxConditionalElements;
    }


    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();

        if(tagName != null){
            result.append("\n    Element - Tag Name: ").append(tagName);
        }
        if(!attributes.isEmpty()) {
            result.append("    Attributes: in ").append(tagName).append(" : ").append(attributes);
        }
        if(content != null) {
            result.append("    Content: ").append(content).append("  ");
        }
        if (!parameterHtmls.isEmpty()) {
            result.append("    Attributes in ").append(tagName).append(" ").append(parameterHtmls.toString());

        }
        if(!parameters.isEmpty()) {
            result.append("    Parameter inside ").append(tagName).append(" Element ").append(parameters);
        }
        if(!children.isEmpty()) {
            result.append("\n    Nested Jsx Inside Element - Tag Name: ").append(tagName).append("\n")
                    .append("    Children: ( ").append(children.toString()).append("\n    )  ");
        }
        if(!jsxConditionalElements.isEmpty()) {
            result.append(" \n    Conditional Jsx Inside Element - Tag Name: ").append(tagName).append("\n")
                    .append("    Conditional Elements: { ").append(jsxConditionalElements.toString()).append("  End Conditional }\n");
        }





        return result.toString();
    }
}
