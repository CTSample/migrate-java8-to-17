
package recipe.usecases;

import javax.el.ExpressionFactory;
import javax.el.FunctionMapper;
import javax.el.MethodExpression;
import javax.el.VariableMapper;
import javax.el.ELContext;
import javax.el.ELResolver;
import javax.xml.soap.SOAPFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.Name;

public class JavaEESample {

    public static void main(String[] args) {
        try {
            ELContext context = new ELContext() {
                @Override
                public ELResolver getELResolver() {
                    return null;
                }

                @Override
                public FunctionMapper getFunctionMapper() {
                    return null;
                }

                @Override
                public VariableMapper getVariableMapper() {
                    return null;
                }
            };

            ExpressionFactory expressionFactory = ExpressionFactory.newInstance();

            MethodExpression methodExpression = expressionFactory.createMethodExpression(
                    context, "#{bean.method}", Boolean.class, new Class<?>[0]);

            System.out.println("MethodExpression created successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            SOAPFactory soapFactory = SOAPFactory.newInstance();
            SOAPElement element1 = soapFactory.createElement("localName", "prefix", "uri");

            Name name = soapFactory.createName("localName", "prefix", "uri");
            SOAPElement element2 = soapFactory.createElement(name);

            System.out.println("SOAPElement created successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
