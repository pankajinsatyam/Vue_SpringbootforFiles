# LangGraph PR reviewer

Our own version of PR-Agent's `/review`, built with LangGraph. It runs next to
PR-Agent so we can compare the two reviews on the same PR (see `COMPARISON.md`).

## How it runs

The workflow `.github/workflows/langgraph-review.yml` runs it when a PR is opened,
or when you comment `/agent-review` on a PR (comment commands work only after the
workflow is merged to `main`).

## The graph

    prepare -> reviewer <-> tools -> structure -> verify -> write_comment

- prepare: PR title, description and diff (with line numbers) become the first message
- reviewer: the LLM reads the diff and decides if it needs to open more files
- tools: read_file / search_code / list_files (read-only, max 12 calls)
- structure: turns the review into fixed JSON (file, line, severity, problem, fix)
- verify: plain Python, drops findings for missing files and bad line numbers
- write_comment: posts one PR comment, listing the files the agent looked at

## Files

    agents/pr_review_agent.py   the graph
    common/code_tools.py        read_file / search_code / list_files
    common/github_pr.py         get PR diff, read .pr_agent.toml, post the comment
    common/llm.py               creates the OpenAI chat model
    run_pr_review.py            entry point used by the workflow
    tests/                      offline tests with a fake LLM

## Test without API keys

    cd pr-review-agent
    pip install -r requirements.txt pytest
    python -m pytest tests -q
