<h1 align="center">
  <img src=https://github.com/SypTitan/slimefly/blob/main/logo/slimefly-logo.png?raw=true alt="SlimeFly logo">
</h1>

**Slimefly** is a Spigot/Paper plugin that lets players fly in their claims and any they have build-level trust in. Download it on [Modrinth](https://modrinth.com/plugin/slimefly).

It is compatible with [GriefPrevention](https://modrinth.com/plugin/griefprevention) and [PlotSquared](https://github.com/IntellectualSites/PlotSquared). For more details, see the compatible plugin list below.


## Configuration

**Note**: This plugin is offered for free **without any warranty**. Support may be bad and I do not offer any promises besides stable versioning. Any major version (x.0.0) indicates a breaking change and will require you to remake your configuration!

### Features

Configurable features include:
- Which plugins to hook into
- Whether to give slowfalling when a player stops flying
- Changing (nearly) all messages sent to players

### Permissions and Commands

| Command | Permission | Description |
|---------|------------|-------------|
|/claimfly [on\|off\|toggle\|status]|slimefly.use|Controls a player's claimfly|
|/claimfly auto [on\|off\|toggle\|status]|slimefly.auto|Controls a player's auto claimfly|
|/claimflyreload|claimfly.admin|Reloads the config|

## Compatible claim plugin details

| Plugin | Detailed trust level required for claimfly |
|--------|-----------------------------------------|
|GriefPrevention|Claim owner or build-level trust|
|PlotSquared|Plot owner, trusted, or member|

## Building and contributing

To build the plugin yourself, clone the repository and run `mvn package`. The built jar will be at target/slimefly-<version>.jar 

Contributors are welcome, just open a pull request!

### AI usage

Any massive AI-generated PR will be rejected. Using AI for smaller things is fine, as long as it does not hurt code quality.
