# Agent skills

## Directories

Use in a project: `.agent/skills` / `.claude/skills`

Use globally: `~/.claude/skills`


## Folder structure

```
skill-name/
    SKILL.md    # Required
    scripts/    # Executable
    references/ # Documentation, context to read and reason over [.md and .txt]
    assets/     # Static files for agent to copy [.docx, .html, logos, fonts]

```

## SKILL.md structure

Required properties (minimal structure)

```
---
name: skill-name
description: A description of what this skill does and when to use it.
---
```

Additional properties:

- license: License name or reference to a bundled license file.
- compatibility: Indicates environment requirements (intended product, system packages, network access, etc.).
- metadata: Arbitrary key-value mapping for additional metadata (a map from string keys to string values).
- allowed-tools: Space-separated string of pre-approved tools the skill may use. (Experimental)


## Use env variables:

Global:
    
    ~/.claude/settings.json

Local:

    .claude/settings.local.json