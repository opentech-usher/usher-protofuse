package top.uhyils.usher.plan;


import java.util.List;
import top.uhyils.usher.common.pojo.NamespaceInfo;
import top.uhyils.usher.common.pojo.ModuleDTO;
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月17日 11时04分
 */
public interface PlanHandler {


    /**
     * 根据公司id和数据库名查询对应表
     *
     * @param userId
     * @param namespaces
     *
     * @return
     */
    List<ModuleDTO> findModuleByUserIdAndNamespace(Long userId, List<String> namespaces);


    /**
     * 查询user
     *
     * @return
     */
    List<LoginUserDTO> queryUser();

    /**
     * 查询所有数据库
     *
     * @return
     */
    List<NamespaceInfo> getAllNamespaceInfo();

    /**
     * 查询调用的表的信息
     *
     * @return
     */
    List<ModuleDTO> queryModule();

}
