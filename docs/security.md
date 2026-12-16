# Security Analysis

**Ticket** (`cu.xetid.ticket`) · 2.2.0 · version code 41

This review covers the [decoded manifest](../app/AndroidManifest.xml) and XML resources of the [documented APK](../README.md#target-metadata). Permission declarations alone do not establish runtime grants or data collection.

## Location and notifications

The manifest requests coarse and precise location, camera and image access. LocationService and NotifyService declare the location and remote messaging foreground service types respectively. Both services and NotifyReceiver declare `exported="false"`. The Maps key in the published manifest has been replaced with `REDACTED`.

## Network and backup configuration

The manifest sets `usesCleartextTraffic="false"`. The [network configuration](../app/res/xml/network_security_config.xml) also disallows cleartext for the listed domains and subdomains. No live traffic was inspected. The manifest enables backup. Neither the [backup rules](../app/res/xml/backup_rules.xml) nor the [data extraction rules](../app/res/xml/data_extraction_rules.xml) list individual file exclusions.

## Reporting concerns

For issues in the original client, contact the application operator privately. For repository corrections, reference the APK version and file path. Keep credentials, personal data and sensitive technical details out of public issues.
