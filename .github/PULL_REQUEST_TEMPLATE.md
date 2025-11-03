## 1. 关联 Issue（Mandatory）
<!-- 必须使用 GitHub 关键词（Fixes/Resolves/Closes）自动关联，示例：Fixes #123 -->
- 关联 Issue：Fixes #

## 2. 修改内容（What Changes Were Made）
<!-- 清晰说明代码修改点，如：文件路径、核心逻辑变更 -->
- [ ] 修改了 `src/utils/token.js` 中的过期时间计算逻辑
- [ ] 添加了 `tests/login.test.js` 单元测试
- [ ] 更新了 `docs/api.md` 中的接口说明

## 3. 修改原因（Why Changes Are Needed）
<!-- 呼应 Issue 中的问题/需求，说明修改的必要性 -->
- 解决 Issue # 中提到的「登录 30 秒后 token 过期」问题
- 原逻辑使用固定 1h 过期时间，现改为根据用户角色动态调整（普通用户 2h，管理员 1h）

## 4. 测试方式（How to Test）
<!-- 提供可验证的测试步骤，确保审核者能验证修改有效性 -->
1. 拉取本分支：`git checkout bugfix/issue-123-login-timeout`
2. 安装依赖：`npm install`
3. 启动项目：`npm run dev`
4. 测试步骤：
    - 使用普通账号登录，查看 token 过期时间是否为 2h
    - 使用管理员账号登录，查看 token 过期时间是否为 1h
    - 等待对应时间后，验证是否正常提示「请重新登录」

## 5. 合规检查（Compliance Check）
<!-- 对照 CONTRIBUTING.md 2 节编码规范，确认以下项 -->
- [ ] 代码符合项目编码风格（已运行 `npm run lint` 无报错）
- [ ] 新功能/修改已添加单元测试（无测试场景需说明原因）
- [ ] 已解决所有合并冲突（`git pull origin main` 无冲突）
- [ ] 已阅读 [CONTRIBUTING.md](链接到你的CONTRIBUTING.md) 中的 PR 规范
