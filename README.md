一、Maven + Spring Core理解
1.理解 IoC（控制反转）和 DI（依赖注入）
  IoC的底层（XML解析、工厂模式、反射），就是让对象的创建和对象的调用交给Spring管理。
  目的为了降低耦合。配置SML，bean标签中有很多属性，常用（id，class）创建对象的时候默认是无参的构造方法。
  DI依赖注入，就是注入属性，DI是IOC的一个实现方式
  
2.学会用注解和 Spring 容器管理对象
  @Service、@Component、@Autowired 注解
  
3.了解 Bean 的生命周期


二、AOP的理解，面向切片编程
将核心关注点从业务逻辑部分隔离开。
1.专业词：
  切面（Aspect）	横切关注点模块，比如日志切面
  连接点（JoinPoint）	可以插入切面的点，比如方法调用、异常抛出
  通知（Advice）	切面要做的具体动作，比如打印日志。类型：@Before、@After、@Around
  切入点（Pointcut）	选择在哪些连接点上执行通知，比如 execution(* addStudent(..))
  织入（Weaving）	把切面和业务代码结合的过程（Spring 在运行时织入）
2.简单的注解
  @Aspect → 标记这是一个切面
  @Component → Spring 扫描成 Bean
  

  
