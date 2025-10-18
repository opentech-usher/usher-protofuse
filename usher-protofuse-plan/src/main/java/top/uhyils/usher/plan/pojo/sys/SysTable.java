package top.uhyils.usher.plan.pojo.sys;


import top.uhyils.usher.plan.pojo.NodeInvokeResult;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2022年09月01日 14时23分
 */
public interface SysTable {

    /**
     * 获取结果
     *
     * @return
     */
    NodeInvokeResult getResult(String tableAlias);
}
