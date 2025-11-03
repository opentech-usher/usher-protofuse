# Contributing Guidelines (贡献指南)



![{"type":"load\_by\_key","key":"banner\_image\_0","image\_type":"search"}]()

Thank you for your interest in contributing to this project! This document outlines the process for submitting contributions and ensures smooth collaboration.

感谢您对本项目的贡献兴趣！本文档规定了提交贡献的流程，以确保协作顺畅高效。



***

## 1. Contribution Process (贡献流程)

### 1.1 Create an Issue First (先创建 Issue)

Before submitting a Pull Request (PR), you **must** create or reference an existing Issue. This helps the team:



* Confirm the problem/feature is aligned with the project's goals

* Avoid duplicate work

* Discuss implementation details in advance

提交 Pull Request (PR) 前，您**必须**先创建新 Issue 或引用已有 Issue。这有助于团队：



* 确认问题 / 功能与项目目标一致

* 避免重复开发

* 提前讨论实现方案

#### How to Create an Issue (Issue 创建规范)

Choose the appropriate Issue template (if provided) and include:



* Clear title (简洁明确的标题)

* Detailed description (问题描述 / 功能需求详情)

* Steps to reproduce (复现步骤，针对 Bug)

* Expected behavior (期望结果)

* Environment (环境信息，如系统、版本)

选择对应 Issue 模板（若有），并包含以下内容：



* 简洁明确的标题

* 问题描述 / 功能需求详情

* 复现步骤（针对 Bug）

* 期望结果

* 环境信息（如系统、版本）

### 1.2 Fork & Clone the Repository (Fork 并克隆仓库)



1. Fork the repository to your GitHub account

2. Clone your forked repo locally:



```
git clone https://github.com/your-username/repo-name.git

cd repo-name
```



1. 将本仓库 Fork 到您的 GitHub 账号

2. 本地克隆 Fork 后的仓库：



```
git clone https://github.com/您的用户名/仓库名称.git

cd 仓库名称
```

### 1.3 Create a Feature Branch (创建功能分支)

Create a branch named after the Issue (use Issue number for clarity):



```
\# For bug fixes (Bug 修复)

git checkout -b bugfix/issue-123-description

\# For new features (新功能)

git checkout -b feature/issue-456-description
```

创建与 Issue 对应的分支（包含 Issue 编号便于识别）：



```
\# Bug 修复分支

git checkout -b bugfix/issue-123-问题描述

\# 新功能分支

git checkout -b feature/issue-456-功能描述
```

### 1.4 Submit a Pull Request (提交 PR)

#### PR Requirements (PR 提交要求)

✅ **Mandatory**: Link to the related Issue in the PR description. Use GitHub keywords (e.g., `Fixes #123`, `Resolves #456`, `Closes #789`) to auto-link.

> Example: "This PR fixes the login timeout bug (Fixes #123). It modifies the token expiration logic..."

✅ **必须项**：在 PR 描述中关联相关 Issue。使用 GitHub 关键词（如 `Fixes #123`、`Resolves #456`、`Closes #789`）实现自动关联。

> 示例："本 PR 修复了登录超时问题（Fixes #123），修改了 Token 过期逻辑..."

✅ PR description must include:



* What changes were made (修改内容)

* Why the changes are needed (修改原因，需与 Issue 呼应)

* How to test the changes (测试方式)

✅ PR 描述需包含：



* 修改内容

* 修改原因（需与 Issue 对应）

* 测试方式

✅ Ensure code follows the project's style guidelines (see Section 2).

✅ 确保代码符合项目编码规范（见第 2 节）。

✅ Resolve all merge conflicts before submitting.

✅ 提交前解决所有合并冲突。



***

## 2. Code Style Guidelines (编码规范)



* Follow the existing code style (indentation, naming conventions, etc.).

* Run linting tools before submitting (if provided in the project: e.g., `npm run lint`, `make lint`).

* Add/update comments for complex logic.

* Include unit tests for new features/bug fixes (if applicable).

* 遵循项目现有代码风格（缩进、命名规范等）。

* 提交前运行代码检查工具（若项目提供：如 `npm run lint`、`make lint`）。

* 复杂逻辑需添加 / 更新注释。

* 新功能 / Bug 修复需配套单元测试（如适用）。



***

## 3. PR Review & Merge (PR 审核与合并)



* The project team will review your PR within 3-5 working days.

* Address review comments promptly (discuss if you disagree).

* Once approved, the maintainer will merge your PR.

* PRs without linked Issue will be closed directly.

* 项目团队将在 3-5 个工作日内审核您的 PR。

* 及时响应审核意见（如有异议可沟通）。

* 审核通过后，维护者将合并 PR。

* 未关联 Issue 的 PR 将被直接关闭。



***

## 4. Contact (联系方式)

If you have questions, feel free to:



* Comment on the related Issue

* Join the project's communication channel (if provided)

如有疑问，可通过以下方式联系：



* 在相关 Issue 下留言

* 加入项目沟通渠道（如提供）



***

## Code of Conduct (行为准则)

By contributing, you agree to abide by the project's Code of Conduct (if applicable).

参与贡献即表示您同意遵守项目行为准则（如适用）。

> （注：文档部分内容可能由 AI 生成）
