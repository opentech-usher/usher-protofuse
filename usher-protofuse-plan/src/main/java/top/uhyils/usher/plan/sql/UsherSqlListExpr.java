package top.uhyils.usher.plan.sql;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLExprImpl;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlExpr;
import com.alibaba.druid.sql.visitor.SQLASTVisitor;
import com.alibaba.fastjson2.JSON;
import java.util.List;
import java.util.Objects;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2021年11月25日 09时24分
 */
public class UsherSqlListExpr extends SQLExprImpl implements MySqlExpr {

    private List<SQLExpr> values;

    public UsherSqlListExpr() {
    }

    public UsherSqlListExpr(List<SQLExpr> values) {
        this.values = values;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof UsherSqlListExpr)) {
            return false;
        }
        UsherSqlListExpr other = (UsherSqlListExpr) o;
        List<SQLExpr> values = other.getValues();
        return Objects.equals(this.values, values);
    }

    @Override
    public int hashCode() {
        return values.hashCode();
    }

    @Override
    public SQLExpr clone() {
        return new UsherSqlListExpr(values);
    }

    public List<SQLExpr> getValues() {
        return values;
    }

    public void setValues(List<SQLExpr> values) {
        this.values = values;
    }

    @Override
    public String toString() {
        List<String> list = UStream.of(values).map(Object::toString).toList();
        return JSON.toJSONString(list);
    }

    @Override
    protected void accept0(SQLASTVisitor visitor) {

    }
}
