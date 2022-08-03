package com.mt.demo.constants;

/**
 * Created by ace on 2017/8/29.
 */
public class CommonConstants {
    public final static String RESOURCE_TYPE_MENU = "menu";
    public final static String RESOURCE_TYPE_BTN = "button";
    public final static Integer MENU_SHOW_FLAG = 1;
    public final static Integer INCLUDE_BTN_FLAG = 1;

    public static final String CONTEXT_KEY_USER_TOKEN = "currentUserToken";

    public static final String CONTEXT_KEY_USER = "contextUser";

    public static final String JWT_KEY_USER_ID = "userId";
    public static final String JWT_KEY_USER_NAME = "userName";
    public static final String JWT_KEY_DEPT_ID = "deptId";
    public static final String JWT_KEY_DEPT_CODE = "deptCode";
    public static final String JWT_KEY_DEPT_NAME = "deptName";
    public static final String JWT_KEY_REGION_ID = "regionId";
    public static final String JWT_KEY_REGION_NAME = "regionName";
    public static final String JWT_KEY_ORGANIZATION_ID = "organizationId";
    public static final String JWT_KEY_ORGANIZATION_CODE = "organizationCode";
    public static final String JWT_KEY_ORGANIZATION_NAME = "organizationName";
    public static final String JWT_KEY_EMP_ID = "empId";
    public static final String JWT_KEY_EMP_NAME = "empName";

    public final static int ROOT = -1;

    public final static int ROOT_ZERO = 0;
    /**
     * 权限关联类型
     */
    public final static String AUTHORITY_TYPE_GROUP = "group";
    /**
     * 个人关联的资源
     */
    public final static String AUTHORITY_TYPE_SINGLE = "single";

    //草鸡管理员
    public final static String SUPER_ADMIN = "1";

    //草鸡管理员
    public final static String SUPER_ADMIN_NAME = "admin";

    //默认密码
    public final static String DEFAULT_PWD = "888888";

    /**
     * 标志
     */
    public final static String FROM = "from";

    /**
     * header 中租户ID
     */
    public final  static String TENANT_ID = "TENANT-ID";

    /**
     * 选择根据租户名选择数据源
     */
    public final  static String TENANT_NAME = "tenant";

    /**
     * 选择根据租户名选择数据源
     */
    public final  static String TENANT_SLAVE_NAME = "slave";

    /**
     * 租户ID
     */
    public final static Integer TENANT_ID_1 = 1;

    /**
     * 租户ID  2
     */
    public final static Integer TENANT_ID_2 = 2;

    /**
     * 来源
     */
    public final static String SOURCE = "source";

    /**
     * 来源服务
     */
    public final static String SOURCE_VALUE = "server";

    /**
     * 前端工程名
     */
    public final static String FRONT_END_PROJECT = "pigx-ui";

    /**
     * 后端工程名
     */
    public final static String BACK_END_PROJECT = "pigx";

    /**
     * 验证码前缀
     */
    public final static String DEFAULT_CODE_KEY = "DEFAULT_CODE_KEY_";

    /**
     * 公共参数
     */
    public final static String PIG_PUBLIC_PARAM_KEY = "PIG_PUBLIC_PARAM_KEY";

    /**
     * 删除
     */
    public final  static String STATUS_DEL = "1";

    /**
     * 启用状态
     */
    public final static String USER_ENABLE_STATE = "1";

    /**
     * 禁用状态
     */
    public final static String USER_DISABLE_STATE = "2";

    /**
     * 锁定状态
     */
    public final static String USER_LOCAK_STATE = "2";

    /**
     * 正常状态
     */
    public final static String USER_NORMAL_STATE = "1";

    /**
     * 正常
     */
    public final static String STATUS_NORMAL = "0";

    /**
     * 锁定
     */
    public final static String STATUS_LOCK = "9";

    /**
     * 菜单
     */
    public final static String MENU = "0";

    /**
     * 菜单
     */
    public final static String BTN = "1";

    /**
     * 按钮id编号前缀
     */
    public final static Integer BTN_ID_PREFIX = 10000000;

    /**
     * 菜单树根节点
     */
    public final static Integer MENU_TREE_ROOT_ID = -1;

    /**
     * 成功标记
     */
    public final static Integer SUCCESS = 0;
    /**
     * 失败标记
     */
    public final static Integer FAIL = 1;

    /**
     * 权限匹配符
     */
    public final static String ASTERISK = "*";

    /**
     * 编码
     */
    public final static String UTF8 = "UTF-8";

    /**
     * header 中版本信息
     */
    public final static String VERSION = "VERSION";


    public final static String GLOBBING = "*";
    public final static String COLON = ":";
    public final static String DOT = ".";
    public final static String EMPTY_STRING = "";

    public final static Boolean TRUE = true;
    public final static Boolean FALSE = false;

    public final static Integer RETRY_TIME = 30;

    /**
     * 装车
     */
    public final static Integer LOADING = 1;

    /**
     * 卸车
     */
    public final static Integer UNLOADING = 2;


    public final static Integer SITE_PARENT_ID = -1;

    /**
     * 默认存储bucket
     */
    public final String BUCKET_NAME = "lengleng";

    /**
     * 资源映射路径 前缀
     */
    public static final String RESOURCE_PREFIX = "/profile";

    //自由选择加急点code
    public static final String FREE_CHOOSE_URGENT_CODE="FREE_CHOOSE_URGENT";
}
