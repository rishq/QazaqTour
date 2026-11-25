package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hd8 extends u84 {
    public final /* synthetic */ byte u;

    public hd8(rd8 rd8Var) {
        this.u = (byte) 1;
    }

    @Override // defpackage.u84
    public final void t(ufu ufuVar, Object obj) {
        String str;
        switch (this.u) {
            case 0:
                bqa bqaVar = (bqa) obj;
                ufuVar.getClass();
                bqaVar.getClass();
                ufuVar.p(1, bqaVar.a);
                ufuVar.p(2, bqaVar.b);
                ufuVar.I(3, bqaVar.c);
                String str2 = bqaVar.d;
                if (str2 == null) {
                    ufuVar.t(4);
                } else {
                    ufuVar.I(4, str2);
                }
                ufuVar.I(5, bqaVar.e);
                ufuVar.I(6, bqaVar.f);
                ufuVar.I(7, bqaVar.h);
                Long l = bqaVar.i;
                if (l == null) {
                    ufuVar.t(8);
                } else {
                    ufuVar.p(8, l.longValue());
                }
                String str3 = bqaVar.j;
                if (str3 == null) {
                    ufuVar.t(9);
                } else {
                    ufuVar.I(9, str3);
                }
                String str4 = bqaVar.k;
                if (str4 == null) {
                    ufuVar.t(10);
                } else {
                    ufuVar.I(10, str4);
                }
                pe8 pe8Var = bqaVar.g;
                ufuVar.I(11, pe8Var.a);
                ufuVar.I(12, pe8Var.b);
                ufuVar.p(13, pe8Var.c);
                break;
            case 1:
                tpa tpaVar = (tpa) obj;
                ufuVar.getClass();
                tpaVar.getClass();
                ufuVar.p(1, tpaVar.a);
                ufuVar.I(2, tpaVar.b);
                ufuVar.s(tpaVar.c, 3);
                ufuVar.s(tpaVar.d, 4);
                Long l2 = tpaVar.e;
                if (l2 == null) {
                    ufuVar.t(5);
                } else {
                    ufuVar.p(5, l2.longValue());
                }
                Long l3 = tpaVar.f;
                if (l3 == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.p(6, l3.longValue());
                }
                spa spaVar = tpaVar.g;
                if (spaVar == null) {
                    ufuVar.t(7);
                } else {
                    int i = qd8.a[spaVar.ordinal()];
                    if (i == 1) {
                        str = "UserGroundReport";
                    } else if (i != 2) {
                        k530.a();
                    } else {
                        str = "DsGroundReport";
                    }
                    ufuVar.I(7, str);
                }
                Long l4 = tpaVar.h;
                if (l4 == null) {
                    ufuVar.t(8);
                } else {
                    ufuVar.p(8, l4.longValue());
                }
                Long l5 = tpaVar.i;
                if (l5 == null) {
                    ufuVar.t(9);
                } else {
                    ufuVar.p(9, l5.longValue());
                }
                Long l6 = tpaVar.j;
                if (l6 == null) {
                    ufuVar.t(10);
                } else {
                    ufuVar.p(10, l6.longValue());
                }
                Long l7 = tpaVar.k;
                if (l7 == null) {
                    ufuVar.t(11);
                } else {
                    ufuVar.p(11, l7.longValue());
                }
                Long l8 = tpaVar.l;
                if (l8 == null) {
                    ufuVar.t(12);
                } else {
                    ufuVar.p(12, l8.longValue());
                }
                rpa rpaVar = tpaVar.m;
                if (rpaVar == null) {
                    ufuVar.t(13);
                } else if (qd8.b[rpaVar.ordinal()] != 1) {
                    k530.a();
                } else {
                    ufuVar.I(13, "PublicLandPartner");
                }
                break;
            case 2:
                z7h z7hVar = (z7h) obj;
                ufuVar.getClass();
                z7hVar.getClass();
                ufuVar.p(1, z7hVar.a);
                ufuVar.p(2, z7hVar.b);
                break;
            case 3:
                uri uriVar = (uri) obj;
                ufuVar.getClass();
                uriVar.getClass();
                ufuVar.p(1, uriVar.getId());
                ufuVar.I(2, uriVar.getDataUid());
                Long remoteId = uriVar.getRemoteId();
                if (remoteId == null) {
                    ufuVar.t(3);
                } else {
                    ufuVar.p(3, remoteId.longValue());
                }
                Long mapRemoteId = uriVar.getMapRemoteId();
                if (mapRemoteId == null) {
                    ufuVar.t(4);
                } else {
                    ufuVar.p(4, mapRemoteId.longValue());
                }
                ufuVar.I(5, uriVar.getStartTime());
                String endTime = uriVar.getEndTime();
                if (endTime == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.I(6, endTime);
                }
                String timeMarkedSafe = uriVar.getTimeMarkedSafe();
                if (timeMarkedSafe == null) {
                    ufuVar.t(7);
                } else {
                    ufuVar.I(7, timeMarkedSafe);
                }
                ufuVar.I(8, uriVar.getActivityUid());
                String sessionUrl = uriVar.getSessionUrl();
                if (sessionUrl != null) {
                    ufuVar.I(9, sessionUrl);
                } else {
                    ufuVar.t(9);
                }
                break;
            case 4:
                u5k u5kVar = (u5k) obj;
                ufuVar.getClass();
                u5kVar.getClass();
                ufuVar.p(1, u5kVar.getId());
                ufuVar.p(2, u5kVar.getMapLocalId());
                ufuVar.p(3, u5kVar.getTrailAttributeId());
                break;
            case 5:
                hht hhtVar = (hht) obj;
                ufuVar.getClass();
                hhtVar.getClass();
                ufuVar.p(1, hhtVar.a);
                Long l9 = hhtVar.b;
                if (l9 == null) {
                    ufuVar.t(2);
                } else {
                    ufuVar.p(2, l9.longValue());
                }
                ufuVar.p(3, hhtVar.c);
                ufuVar.I(4, hhtVar.d);
                String str5 = hhtVar.e;
                if (str5 == null) {
                    ufuVar.t(5);
                } else {
                    ufuVar.I(5, str5);
                }
                Long l10 = hhtVar.f;
                if (l10 == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.p(6, l10.longValue());
                }
                String str6 = hhtVar.g;
                if (str6 == null) {
                    ufuVar.t(7);
                } else {
                    ufuVar.I(7, str6);
                }
                String str7 = hhtVar.h;
                if (str7 == null) {
                    ufuVar.t(8);
                } else {
                    ufuVar.I(8, str7);
                }
                String str8 = hhtVar.i;
                if (str8 == null) {
                    ufuVar.t(9);
                } else {
                    ufuVar.I(9, str8);
                }
                ufuVar.I(10, hhtVar.j);
                ufuVar.p(11, hhtVar.k);
                Integer num = hhtVar.l;
                if (num == null) {
                    ufuVar.t(12);
                } else {
                    ufuVar.p(12, num.intValue());
                }
                ufuVar.p(13, hhtVar.m ? 1L : 0L);
                ufuVar.I(14, hhtVar.n);
                fht fhtVar = hhtVar.o;
                if (fhtVar != null) {
                    String str9 = fhtVar.a;
                    if (str9 == null) {
                        ufuVar.t(15);
                    } else {
                        ufuVar.I(15, str9);
                    }
                    String str10 = fhtVar.b;
                    if (str10 == null) {
                        ufuVar.t(16);
                    } else {
                        ufuVar.I(16, str10);
                    }
                } else {
                    ufuVar.t(15);
                    ufuVar.t(16);
                }
                eht ehtVar = hhtVar.p;
                if (ehtVar != null) {
                    Long l11 = ehtVar.a;
                    if (l11 == null) {
                        ufuVar.t(17);
                    } else {
                        ufuVar.p(17, l11.longValue());
                    }
                    String str11 = ehtVar.b;
                    if (str11 == null) {
                        ufuVar.t(18);
                    } else {
                        ufuVar.I(18, str11);
                    }
                    String str12 = ehtVar.c;
                    if (str12 == null) {
                        ufuVar.t(19);
                    } else {
                        ufuVar.I(19, str12);
                    }
                    String str13 = ehtVar.d;
                    if (str13 == null) {
                        ufuVar.t(20);
                    } else {
                        ufuVar.I(20, str13);
                    }
                } else {
                    ufuVar.t(17);
                    ufuVar.t(18);
                    ufuVar.t(19);
                    ufuVar.t(20);
                }
                ght ghtVar = hhtVar.q;
                if (ghtVar == null) {
                    ufuVar.t(21);
                    ufuVar.t(22);
                } else {
                    Integer num2 = ghtVar.a;
                    if (num2 == null) {
                        ufuVar.t(21);
                    } else {
                        ufuVar.p(21, num2.intValue());
                    }
                    String str14 = ghtVar.b;
                    if (str14 != null) {
                        ufuVar.I(22, str14);
                    } else {
                        ufuVar.t(22);
                    }
                }
                break;
            case 6:
                hra hraVar = (hra) obj;
                ufuVar.getClass();
                hraVar.getClass();
                ufuVar.p(1, hraVar.getId());
                ufuVar.p(2, hraVar.getReviewLocalId());
                ufuVar.I(3, hraVar.getDifficultyReasonUid());
                break;
            case 7:
                snt sntVar = (snt) obj;
                ufuVar.getClass();
                sntVar.getClass();
                ufuVar.p(1, sntVar.a);
                ufuVar.I(2, sntVar.b);
                ufuVar.I(3, sntVar.c);
                break;
            case 8:
                unt untVar = (unt) obj;
                ufuVar.getClass();
                untVar.getClass();
                ufuVar.p(1, untVar.getId());
                ufuVar.p(2, untVar.getReviewLocalId());
                ufuVar.I(3, untVar.getParkingConditionUid());
                break;
            case 9:
                xnt xntVar = (xnt) obj;
                ufuVar.getClass();
                xntVar.getClass();
                ufuVar.p(1, xntVar.getId());
                ufuVar.p(2, xntVar.getReviewLocalId());
                ufuVar.I(3, xntVar.getRatingReasonUid());
                break;
            case 10:
                fot fotVar = (fot) obj;
                ufuVar.getClass();
                fotVar.getClass();
                ufuVar.p(1, fotVar.a);
                ufuVar.p(2, fotVar.b);
                ufuVar.I(3, fotVar.c);
                ufuVar.I(4, fotVar.d);
                ufuVar.I(5, fotVar.e);
                ufuVar.I(6, fotVar.f);
                break;
            case 11:
                hqt hqtVar = (hqt) obj;
                ufuVar.getClass();
                hqtVar.getClass();
                ufuVar.p(1, hqtVar.a);
                Long l12 = hqtVar.b;
                if (l12 == null) {
                    ufuVar.t(2);
                } else {
                    ufuVar.p(2, l12.longValue());
                }
                ufuVar.p(3, hqtVar.c ? 1L : 0L);
                ufuVar.p(4, hqtVar.d ? 1L : 0L);
                break;
            case 12:
                y700 y700Var = (y700) obj;
                ufuVar.getClass();
                y700Var.getClass();
                ufuVar.p(1, y700Var.a);
                ufuVar.p(2, y700Var.b ? 1L : 0L);
                ufuVar.p(3, y700Var.c ? 1L : 0L);
                ufuVar.p(4, y700Var.d ? 1L : 0L);
                ufuVar.p(5, y700Var.e ? 1L : 0L);
                break;
            default:
                o900 o900Var = (o900) obj;
                ufuVar.getClass();
                o900Var.getClass();
                ufuVar.p(1, o900Var.a);
                ufuVar.p(2, o900Var.b);
                break;
        }
    }

    @Override // defpackage.u84
    public final String v() {
        switch (this.u) {
            case 0:
                return "INSERT OR ABORT INTO `table_log_property` (`_rowId`,`timestamp`,`key`,`value`,`subsystem`,`category`,`scope`,`sessionId`,`processId`,`threadId`,`sourceInfo_file`,`sourceInfo_function`,`sourceInfo_line`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR ABORT INTO `table_condition_report` (`_rowId`,`uid`,`latitude`,`longitude`,`timestampMillis`,`geoServiceId`,`source`,`sourceId`,`userId`,`mapRemoteId`,`trailId`,`expiresAtMillis`,`reportedByType`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            case 2:
                return "INSERT OR ABORT INTO `table_join_map_to_condition_report` (`map_local_id`,`condition_report_row_id`) VALUES (?,?)";
            case 3:
                return "INSERT OR ABORT INTO `lifelines` (`id`,`dataUid`,`remoteId`,`mapRemoteId`,`startTime`,`endTime`,`timeMarkedSafe`,`activityUid`,`sessionUrl`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            case 4:
                return "INSERT OR ABORT INTO `MapObstacle` (`id`,`mapLocalId`,`trailAttributeId`) VALUES (nullif(?, 0),?,?)";
            case 5:
                return "INSERT OR REPLACE INTO `table_reviews` (`local_id`,`canonical_id`,`canonical_trail_id`,`created_at`,`updated_at`,`user_remote_id`,`comment`,`comment_original`,`comment_locale`,`date`,`rating`,`difficulty`,`is_first_review`,`trail_name`,`review_activity_type_name`,`review_activity_type_uid`,`associated_recording_remote_id`,`associated_recording_slug`,`associated_recording_name`,`associated_recording_content_privacy`,`upvote_count`,`current_user_vote_type`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR ABORT INTO `ReviewDifficultyReason` (`id`,`reviewLocalId`,`difficultyReasonUid`) VALUES (nullif(?, 0),?,?)";
            case 7:
                return "INSERT OR REPLACE INTO `table_review_obstacles` (`review_local_id`,`obstacle_uid`,`name`) VALUES (?,?,?)";
            case 8:
                return "INSERT OR ABORT INTO `ReviewParkingCondition` (`id`,`reviewLocalId`,`parkingConditionUid`) VALUES (nullif(?, 0),?,?)";
            case 9:
                return "INSERT OR ABORT INTO `ReviewRatingReason` (`id`,`reviewLocalId`,`ratingReasonUid`) VALUES (nullif(?, 0),?,?)";
            case 10:
                return "INSERT OR REPLACE INTO `table_review_replies` (`review_local_id`,`reply_canonical_id`,`comment`,`comment_original`,`comment_lang`,`created`) VALUES (?,?,?,?,?,?)";
            case 11:
                return "INSERT OR REPLACE INTO `table_review_sync_state` (`review_local_id`,`review_canonical_id`,`is_marked_for_sync`,`is_marked_for_deletion`) VALUES (?,?,?,?)";
            case 12:
                return "INSERT OR REPLACE INTO `trail_gallery_sections_available` (`trail_remote_id`,`sights`,`months`,`latest`,`tour`) VALUES (?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `trail_hero_images` (`trail_remote_id`,`hero_image_remote_id`) VALUES (?,?)";
        }
    }

    public /* synthetic */ hd8(byte b) {
        this.u = b;
    }
}
