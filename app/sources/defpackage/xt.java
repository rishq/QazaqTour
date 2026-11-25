package defpackage;

import java.sql.SQLException;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xt extends ht10 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xt(int i, int i2, ofy ofyVar, byte b) {
        super(i, i2, ofyVar);
        this.e = b;
    }

    @Override // defpackage.ht10, defpackage.r3l
    public final void a(q0e q0eVar) throws SQLException {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        Object fctVar4;
        Object fctVar5;
        byte b = this.e;
        String str = "";
        ofy ofyVar = this.c;
        q0eVar.getClass();
        switch (b) {
            case 0:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "AddContentPrivacyToMapMarkersMigration", "AddContentPrivacyToMapMarkersMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE map_markers ADD COLUMN content_privacy STRING NULL");
                } catch (android.database.SQLException e) {
                    tfj.k(ofyVar.a(), "AddContentPrivacyToMapMarkersMigration", "Migration failure adding content_privacy column to table map_markers", e, null, null, 24);
                }
                try {
                    q0eVar.g("ALTER TABLE map_markers ADD COLUMN is_global INTEGER DEFAULT 0");
                    return;
                } catch (android.database.SQLException e2) {
                    tfj.k(ofyVar.a(), "AddContentPrivacyToMapMarkersMigration", "Migration failure adding is_global column to table map_markers", e2, null, null, 24);
                    return;
                }
            case 1:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "AddWaypointCategoryIdToMapMarkersMigration", "AddWaypointCategoryIdToMapMarkersMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE map_markers ADD COLUMN waypoint_category_id INTEGER");
                    return;
                } catch (android.database.SQLException e3) {
                    tfj.k(ofyVar.a(), "AddWaypointCategoryIdToMapMarkersMigration", "Migration failure adding waypoint_category_id column to table map_markers", e3, null, null, 24);
                    return;
                }
            case 2:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "ReviewVotesMigration", "Adding helpful vote columns to table_reviews", null, 12);
                try {
                    ect ectVar = gct.c;
                    q0eVar.g("ALTER TABLE table_reviews ADD COLUMN upvote_count INTEGER");
                    q0eVar.g("ALTER TABLE table_reviews ADD COLUMN current_user_vote_type TEXT");
                    fctVar3 = Unit.a;
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar3 = new fct(th);
                }
                Throwable thB = gct.b(fctVar3);
                if (thB != null) {
                    tfj.k(ofyVar.a(), "ReviewVotesMigration", "Failure adding helpful vote columns to table_reviews", thB, null, null, 24);
                    return;
                }
                return;
            case 3:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "SearchHistoryItemExploreCollectionInfoMigration", "Adding exploreCollectionInfo column to SearchHistoryItem", null, 12);
                try {
                    ect ectVar3 = gct.c;
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN exploreCollectionInfo TEXT");
                    fctVar4 = Unit.a;
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar4 = new fct(th2);
                }
                Throwable thB2 = gct.b(fctVar4);
                if (thB2 != null) {
                    tfj.k(ofyVar.a(), "SearchHistoryItemExploreCollectionInfoMigration", "ALTER TABLE failed, performing destructive fallback", thB2, null, null, 24);
                    try {
                        q0eVar.g("DROP TABLE IF EXISTS `SearchHistoryItem`");
                        q0eVar.g("CREATE TABLE IF NOT EXISTS `SearchHistoryItem` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `subtext` TEXT NOT NULL, `type` TEXT NOT NULL, `algoliaId` TEXT NOT NULL, `created_at` INTEGER NOT NULL, `subType` TEXT, `filterAttribute` TEXT, `guideSearchInfo` TEXT, `relatedGuides` TEXT, `areaType` TEXT, `stateName` TEXT, `countryName` TEXT, `reviewItem` TEXT, `sponsoredListInfo` TEXT, `exploreCollectionInfo` TEXT)");
                        fctVar5 = Unit.a;
                        break;
                    } catch (Throwable th3) {
                        ect ectVar5 = gct.c;
                        fctVar5 = new fct(th3);
                    }
                    Throwable thB3 = gct.b(fctVar5);
                    if (thB3 != null) {
                        tfj.k(ofyVar.a(), "SearchHistoryItemExploreCollectionInfoMigration", "Destructive fallback also failed", thB3, null, null, 24);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "SearchHistoryItemReviewItemMigration", "SearchHistoryItemReviewItemMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN reviewItem TEXT");
                    return;
                } catch (SQLException e4) {
                    tfj.k(ofyVar.a(), "SearchHistoryItemReviewItemMigration", "Migration failure adding column to table SearchHistoryItemReviewItemMigration", e4, null, null, 24);
                    return;
                }
            case 5:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "SearchHistoryItemSponsoredListInfoMigration", "Adding sponsoredListInfo column to SearchHistoryItem", null, 12);
                try {
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN sponsoredListInfo TEXT");
                    return;
                } catch (Exception e5) {
                    tfj.k(ofyVar.a(), "SearchHistoryItemSponsoredListInfoMigration", "ALTER TABLE failed, performing destructive fallback", e5, null, null, 24);
                    try {
                        q0eVar.g("DROP TABLE IF EXISTS `SearchHistoryItem`");
                        q0eVar.g("CREATE TABLE IF NOT EXISTS `SearchHistoryItem` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `subtext` TEXT NOT NULL, `type` TEXT NOT NULL, `algoliaId` TEXT NOT NULL, `created_at` INTEGER NOT NULL, `subType` TEXT, `filterAttribute` TEXT, `guideSearchInfo` TEXT, `relatedGuides` TEXT, `areaType` TEXT, `stateName` TEXT, `countryName` TEXT, `reviewItem` TEXT, `sponsoredListInfo` TEXT)");
                        return;
                    } catch (Exception e6) {
                        tfj.k(ofyVar.a(), "SearchHistoryItemSponsoredListInfoMigration", "Destructive fallback also failed", e6, null, null, 24);
                        return;
                    }
                }
            case 6:
                super.a(q0eVar);
                new s5d((byte) 2);
                gvp gvpVar = new gvp("UserDatabase", "FriendsConnectionMigration");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                try {
                    q0eVar.g("DROP TABLE friend_connections");
                    if (StringsKt.T("")) {
                        str = null;
                    }
                    if (str != null) {
                        ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                    }
                    lgjVar.c(gvpVar);
                    return;
                } catch (Throwable th4) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Error migrating friend connections", th4, null, null, 24);
                    throw th4;
                }
            case 7:
                super.a(q0eVar);
                q0eVar.g("UPDATE maps SET data_uid =  (lower(hex(randomblob(4))) || lower(hex(randomblob(2))) || substr(lower(hex(randomblob(2))),2) ||  substr('89ab',abs(random()) % 4 + 1, 1) || substr(lower(hex(randomblob(2))),2) || lower(hex(randomblob(6)))) WHERE data_uid = 'PLACEHOLDER'");
                return;
            case 8:
                try {
                    ect ectVar6 = gct.c;
                    q0eVar.g("ALTER TABLE maps ADD COLUMN difficulty INTEGER DEFAULT 0");
                    fctVar = Unit.a;
                    break;
                } catch (Throwable th5) {
                    ect ectVar7 = gct.c;
                    fctVar = new fct(th5);
                }
                Throwable thB4 = gct.b(fctVar);
                if (thB4 != null) {
                    tfj.k(ofyVar.a(), "MapDifficultyMigration", "Migration failure adding column difficulty to table maps", thB4, null, null, 24);
                    return;
                }
                return;
            case 9:
                try {
                    ect ectVar8 = gct.c;
                    q0eVar.g("ALTER TABLE maps ADD COLUMN parking_condition_uids STRING NULL");
                    fctVar2 = Unit.a;
                    break;
                } catch (Throwable th6) {
                    ect ectVar9 = gct.c;
                    fctVar2 = new fct(th6);
                }
                Throwable thB5 = gct.b(fctVar2);
                if (thB5 != null) {
                    tfj.k(ofyVar.a(), "MapParkingConditionUidMigration", "Migration failure adding column parking_condition_uids to table maps", thB5, null, null, 24);
                    return;
                }
                return;
            case 10:
                super.a(q0eVar);
                hvp hvpVar = new hvp("UserDatabase", "ReviewReplyMigration");
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `ReviewReply` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remoteId` INTEGER NOT NULL, `reviewRemoteId` INTEGER NOT NULL, `comment` TEXT NOT NULL, `commentSource` TEXT, `created` TEXT NOT NULL, `updated` TEXT NOT NULL)");
                    hvpVar.e("Tables created");
                    q0eVar.g("CREATE INDEX IF NOT EXISTS `index_ReviewReply_id` ON `ReviewReply` (`id`)");
                    q0eVar.g("CREATE INDEX IF NOT EXISTS `index_ReviewReply_remoteId` ON `ReviewReply` (`remoteId`)");
                    q0eVar.g("CREATE INDEX IF NOT EXISTS `index_ReviewReply_reviewRemoteId` ON `ReviewReply` (`reviewRemoteId`)");
                    hvpVar.e("Indices created");
                    hvpVar.b("");
                    return;
                } catch (Throwable th7) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Error migrating user list items", th7, null, null, 24);
                    throw th7;
                }
            case 11:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "UserDatabase", "SearchHistoryItemSubTypeMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN areaType TEXT");
                    return;
                } catch (SQLException e7) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Migration failure adding column to table SearchHistoryItemSubTypeMigration", e7, null, null, 24);
                    throw e7;
                }
            case 12:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "UserDatabase", "SearchHistoryItemSubTypeMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN guideSearchInfo TEXT");
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN relatedGuides TEXT");
                    return;
                } catch (SQLException e8) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Migration failure adding column to table SearchHistoryItemSubTypeMigration", e8, null, null, 24);
                    throw e8;
                }
            case 13:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "UserDatabase", "SearchHistoryItemSubTypeMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN subType TEXT");
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN filterAttribute TEXT");
                    return;
                } catch (SQLException e9) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Migration failure adding subtype column to table SearchHistoryItemSubTypeMigration", e9, null, null, 24);
                    throw e9;
                }
            case 14:
                super.a(q0eVar);
                new s5d((byte) 2);
                gvp gvpVar2 = new gvp("UserDatabase", "SearchHistoryItemMigration");
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                lgj lgjVar2 = new lgj(new anc(new z(aaaVar2), qfj.INFO), (byte) 0);
                lgjVar2.f(gvpVar2);
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `SearchHistoryItem` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `subtext` TEXT NOT NULL, `type` TEXT NOT NULL, `algoliaId` TEXT NOT NULL, `created_at` INTEGER NOT NULL)");
                    ((ykg) lgjVar2.o()).g(gvpVar2, new ruw("Tables created", gvpVar2.asSpanRoot()), hvw.a("Tables created"));
                    if (StringsKt.T("")) {
                        str = null;
                    }
                    if (str != null) {
                        ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(str, gvpVar2.asSpanRoot()), hvw.a(str));
                    }
                    lgjVar2.c(gvpVar2);
                    return;
                } catch (Throwable th8) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Error migrating user list items", th8, null, null, 24);
                    throw th8;
                }
            case 15:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "UserDatabase", "TrailConditionsMigration", null, 12);
                q0eVar.g("CREATE TABLE IF NOT EXISTS `ReviewObstacle` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `reviewLocalId` INTEGER NOT NULL, `trailAttributeId` INTEGER NOT NULL)");
                q0eVar.g("CREATE  INDEX IF NOT EXISTS `index_ReviewObstacle_reviewLocalId_trailAttributeId` ON `ReviewObstacle` (`reviewLocalId`, `trailAttributeId`)");
                q0eVar.g("CREATE TABLE IF NOT EXISTS `MapObstacle` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mapLocalId` INTEGER NOT NULL, `trailAttributeId` INTEGER NOT NULL)");
                q0eVar.g("CREATE  INDEX IF NOT EXISTS `index_MapObstacle_mapLocalId_trailAttributeId` ON `MapObstacle` (`mapLocalId`, `trailAttributeId`)");
                return;
            case 16:
                super.a(q0eVar);
                tfj.b(ofyVar.a(), "UserDatabase", "UserListItem2MetadataMigration", null, 12);
                try {
                    q0eVar.g("ALTER TABLE UserListItem2 ADD COLUMN createdAt TEXT");
                    q0eVar.g("ALTER TABLE UserListItem2 ADD COLUMN updatedAt TEXT");
                    return;
                } catch (Throwable th9) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Migration failure adding createdAt and/or updatedAt columns to table UserListItem2", th9, null, null, 24);
                    throw th9;
                }
            default:
                super.a(q0eVar);
                hvp hvpVar2 = new hvp("UserDatabase", "UserListItem2Migration");
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `UserListItem2` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remoteId` INTEGER, `listLocalId` INTEGER NOT NULL, `type` TEXT NOT NULL, `itemRemoteId` INTEGER, `itemLocalId` INTEGER, `sortOrder` INTEGER NOT NULL, `markedForSync` INTEGER NOT NULL, `markedForDeletion` INTEGER NOT NULL)");
                    q0eVar.g("CREATE  INDEX `index_UserListItem2_listLocalId` ON `UserListItem2` (`listLocalId`)");
                    q0eVar.g("CREATE  INDEX `index_UserListItem2_remoteId` ON `UserListItem2` (`remoteId`)");
                    q0eVar.g("CREATE  INDEX `index_UserListItem2_markedForSync` ON `UserListItem2` (`markedForSync`)");
                    q0eVar.g("CREATE  INDEX `index_UserListItem2_markedForDeletion` ON `UserListItem2` (`markedForDeletion`)");
                    q0eVar.g("CREATE UNIQUE INDEX `index_UserListItem2_itemLocalId_itemRemoteId_type_listLocalId` ON `UserListItem2` (`itemLocalId`, `itemRemoteId`, `type`, `listLocalId`)");
                    hvpVar2.e("Tables created");
                    q0eVar.g("INSERT INTO UserListItem2(remoteId, listLocalId, itemRemoteId, type, sortOrder, markedForSync, markedForDeletion) SELECT remote_id, list_id, trail_remote_id, 'trail', sort_order, isMarkedForSync, isMarkedForDeletion FROM UserListItems WHERE trail_remote_id IS NOT NULL");
                    hvpVar2.e("Data migrated");
                    q0eVar.g("DROP TABLE userlistitems");
                    hvpVar2.b("");
                    return;
                } catch (Throwable th10) {
                    tfj.k(ofyVar.a(), "UserDatabase", "Error migrating user list items", th10, null, null, 24);
                    throw th10;
                }
        }
    }
}
