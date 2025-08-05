package doc;

/**
 * 文档注释，只用于类上，方法上从，常量上
 * 文档注释可以使用javadoc命令生成手册
 * 在类上使用时用于解释当前类的整体功能是什么
 *
 * @author 小肾唉      作者
 * @version 1.0       版本号
 * @see String    参考参见哪个类
 * @since JDK1.0        始于哪个版本
 */
public class docDemo {
    /**
     * 是sayHello方法中的问候语
     */
    public  static final String INFO="你好";
    /**
     * 对给定的用户生成问候语
     * @param name
     * @return
     */
    public String sayHello(String name){
        return INFO+name;
    }

}

