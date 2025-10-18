package top.uhyils.usher.plan;


import java.util.List;
import top.uhyils.usher.common.pojo.DatabaseInfo;
import top.uhyils.usher.common.pojo.TableDTO;
import top.uhyils.usher.common.user.LoginUserDTO;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月17日 11时04分
 */
public interface PlanHandler {


    /**
     * 根据公司id和数据库名查询对应表
     *
     * @param userId
     * @param databases
     *
     * @return
     */
    List<TableDTO> findTableByCompanyAndDatabase(Long userId, List<String> databases);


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
    List<DatabaseInfo> getAllDatabaseInfo();

    /**
     * 查询调用的表的信息
     *
     * @return
     */
    List<TableDTO> queryTable();

}
