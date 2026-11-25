package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class za5 extends zi3 {
    public final /* synthetic */ byte l;

    public za5(dc8 dc8Var) {
        this.l = (byte) 4;
    }

    @Override // defpackage.zi3
    public final void m(ufu ufuVar, Object obj) {
        String str;
        switch (this.l) {
            case 0:
                hht hhtVar = (hht) obj;
                ufuVar.getClass();
                hhtVar.getClass();
                ufuVar.p(1, hhtVar.a);
                break;
            case 1:
                c1k c1kVar = (c1k) obj;
                ufuVar.getClass();
                c1kVar.getClass();
                long j = c1kVar.a;
                ufuVar.p(1, j);
                ufuVar.p(2, c1kVar.b);
                ufuVar.p(3, c1kVar.c);
                String str2 = c1kVar.d;
                ufuVar.I(4, str2);
                ufuVar.p(5, j);
                ufuVar.I(6, str2);
                break;
            case 2:
                qpa qpaVar = (qpa) obj;
                ufuVar.getClass();
                qpaVar.getClass();
                long j2 = qpaVar.a;
                ufuVar.p(1, j2);
                ufuVar.I(2, qpaVar.b);
                ufuVar.I(3, qpaVar.c);
                ufuVar.I(4, qpaVar.d);
                ufuVar.I(5, qpaVar.e);
                ufuVar.I(6, qpaVar.f);
                ufuVar.p(7, j2);
                break;
            case 3:
                ypa ypaVar = (ypa) obj;
                ufuVar.getClass();
                ypaVar.getClass();
                long j3 = ypaVar.a;
                ufuVar.p(1, j3);
                ufuVar.p(2, ypaVar.b);
                ufuVar.I(3, ypaVar.c);
                ufuVar.I(4, ypaVar.d);
                String str3 = ypaVar.e;
                if (str3 == null) {
                    ufuVar.t(5);
                } else {
                    ufuVar.I(5, str3);
                }
                Double d = ypaVar.g;
                if (d == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.s(d.doubleValue(), 6);
                }
                ufuVar.p(7, ypaVar.h ? 1L : 0L);
                String str4 = ypaVar.i;
                if (str4 == null) {
                    ufuVar.t(8);
                } else {
                    ufuVar.I(8, str4);
                }
                String str5 = ypaVar.j;
                if (str5 == null) {
                    ufuVar.t(9);
                } else {
                    ufuVar.I(9, str5);
                }
                qph qphVar = ypaVar.f;
                ufuVar.s(qphVar.a, 10);
                ufuVar.s(qphVar.b, 11);
                ufuVar.s(qphVar.c, 12);
                ufuVar.p(13, j3);
                break;
            case 4:
                nqa nqaVar = (nqa) obj;
                ufuVar.getClass();
                nqaVar.getClass();
                long j4 = nqaVar.a;
                ufuVar.p(1, j4);
                Long l = nqaVar.b;
                if (l == null) {
                    ufuVar.t(2);
                } else {
                    ufuVar.p(2, l.longValue());
                }
                String str6 = nqaVar.c;
                if (str6 == null) {
                    ufuVar.t(3);
                } else {
                    ufuVar.I(3, str6);
                }
                ufuVar.I(4, nqaVar.d);
                String str7 = nqaVar.e;
                if (str7 == null) {
                    ufuVar.t(5);
                } else {
                    ufuVar.I(5, str7);
                }
                jqa jqaVar = nqaVar.f;
                if (jqaVar != null) {
                    ufuVar.p(6, jqaVar.c);
                    mqa mqaVar = jqaVar.a;
                    if (mqaVar != null) {
                        ufuVar.p(7, mqaVar.a);
                        ufuVar.I(8, mqaVar.b);
                        Double d2 = mqaVar.c;
                        if (d2 == null) {
                            ufuVar.t(9);
                        } else {
                            ufuVar.s(d2.doubleValue(), 9);
                        }
                        ufuVar.p(10, mqaVar.d);
                        ufuVar.s(mqaVar.e, 11);
                    } else {
                        ufuVar.t(7);
                        ufuVar.t(8);
                        ufuVar.t(9);
                        ufuVar.t(10);
                        ufuVar.t(11);
                    }
                    iqa iqaVar = jqaVar.b;
                    if (iqaVar != null) {
                        ufuVar.s(iqaVar.a, 12);
                        ufuVar.s(iqaVar.b, 13);
                        Double d3 = iqaVar.c;
                        if (d3 == null) {
                            ufuVar.t(14);
                        } else {
                            ufuVar.s(d3.doubleValue(), 14);
                        }
                    } else {
                        ufuVar.t(12);
                        ufuVar.t(13);
                        ufuVar.t(14);
                    }
                } else {
                    ufuVar.t(6);
                    ufuVar.t(7);
                    ufuVar.t(8);
                    ufuVar.t(9);
                    ufuVar.t(10);
                    ufuVar.t(11);
                    ufuVar.t(12);
                    ufuVar.t(13);
                    ufuVar.t(14);
                }
                kqa kqaVar = nqaVar.g;
                if (kqaVar != null) {
                    ufuVar.p(15, kqaVar.a);
                    int i = ac8.f[kqaVar.b.ordinal()];
                    if (i == 1) {
                        str = "ACTIVE";
                    } else if (i != 2) {
                        k530.a();
                    } else {
                        str = "PENDING";
                    }
                    ufuVar.I(16, str);
                } else {
                    ufuVar.t(15);
                    ufuVar.t(16);
                }
                ufuVar.p(17, j4);
                break;
            case 5:
                sqa sqaVar = (sqa) obj;
                ufuVar.getClass();
                sqaVar.getClass();
                long j5 = sqaVar.a;
                ufuVar.p(1, j5);
                Long l2 = sqaVar.b;
                if (l2 == null) {
                    ufuVar.t(2);
                } else {
                    ufuVar.p(2, l2.longValue());
                }
                ufuVar.p(3, sqaVar.c);
                ufuVar.s(sqaVar.d, 4);
                ufuVar.I(5, sqaVar.e);
                String str8 = sqaVar.f;
                if (str8 == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.I(6, str8);
                }
                pqa pqaVar = sqaVar.g;
                if (pqaVar != null) {
                    ufuVar.I(7, pqaVar.a);
                    String str9 = pqaVar.b;
                    if (str9 == null) {
                        ufuVar.t(8);
                    } else {
                        ufuVar.I(8, str9);
                    }
                    String str10 = pqaVar.c;
                    if (str10 == null) {
                        ufuVar.t(9);
                    } else {
                        ufuVar.I(9, str10);
                    }
                } else {
                    ufuVar.t(7);
                    ufuVar.t(8);
                    ufuVar.t(9);
                }
                rqa rqaVar = sqaVar.h;
                if (rqaVar != null) {
                    String str11 = rqaVar.a;
                    if (str11 == null) {
                        ufuVar.t(10);
                    } else {
                        ufuVar.I(10, str11);
                    }
                    String str12 = rqaVar.b;
                    if (str12 == null) {
                        ufuVar.t(11);
                    } else {
                        ufuVar.I(11, str12);
                    }
                } else {
                    ufuVar.t(10);
                    ufuVar.t(11);
                }
                qqa qqaVar = sqaVar.i;
                if (qqaVar != null) {
                    String str13 = qqaVar.a;
                    if (str13 == null) {
                        ufuVar.t(12);
                    } else {
                        ufuVar.I(12, str13);
                    }
                    String str14 = qqaVar.b;
                    if (str14 == null) {
                        ufuVar.t(13);
                    } else {
                        ufuVar.I(13, str14);
                    }
                    Boolean bool = qqaVar.c;
                    Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
                    if (numValueOf == null) {
                        ufuVar.t(14);
                    } else {
                        ufuVar.p(14, numValueOf.intValue());
                    }
                } else {
                    ufuVar.t(12);
                    ufuVar.t(13);
                    ufuVar.t(14);
                }
                ufuVar.p(15, j5);
                break;
            case 6:
                tqa tqaVar = (tqa) obj;
                ufuVar.getClass();
                tqaVar.getClass();
                long j6 = tqaVar.a;
                ufuVar.p(1, j6);
                ufuVar.p(2, tqaVar.b);
                ufuVar.I(3, tqaVar.c);
                String str15 = tqaVar.d;
                if (str15 == null) {
                    ufuVar.t(4);
                } else {
                    ufuVar.I(4, str15);
                }
                String str16 = tqaVar.e;
                if (str16 == null) {
                    ufuVar.t(5);
                } else {
                    ufuVar.I(5, str16);
                }
                ufuVar.p(6, j6);
                break;
            case 7:
                oqa oqaVar = (oqa) obj;
                ufuVar.getClass();
                oqaVar.getClass();
                long j7 = oqaVar.a;
                ufuVar.p(1, j7);
                ufuVar.p(2, oqaVar.b);
                ufuVar.p(3, oqaVar.c);
                ufuVar.p(4, j7);
                break;
            case 8:
                dra draVar = (dra) obj;
                ufuVar.getClass();
                draVar.getClass();
                long j8 = draVar.a;
                ufuVar.p(1, j8);
                ufuVar.p(2, draVar.b);
                ufuVar.I(3, draVar.c);
                ufuVar.I(4, draVar.e);
                String str17 = draVar.f;
                if (str17 == null) {
                    ufuVar.t(5);
                } else {
                    ufuVar.I(5, str17);
                }
                Double d4 = draVar.h;
                if (d4 == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.s(d4.doubleValue(), 6);
                }
                ufuVar.p(7, draVar.i ? 1L : 0L);
                String str18 = draVar.j;
                if (str18 == null) {
                    ufuVar.t(8);
                } else {
                    ufuVar.I(8, str18);
                }
                String str19 = draVar.k;
                if (str19 == null) {
                    ufuVar.t(9);
                } else {
                    ufuVar.I(9, str19);
                }
                nmq nmqVar = draVar.d;
                if (nmqVar != null) {
                    String str20 = nmqVar.a;
                    if (str20 == null) {
                        ufuVar.t(10);
                    } else {
                        ufuVar.I(10, str20);
                    }
                    String str21 = nmqVar.b;
                    if (str21 == null) {
                        ufuVar.t(11);
                    } else {
                        ufuVar.I(11, str21);
                    }
                } else {
                    ufuVar.t(10);
                    ufuVar.t(11);
                }
                smq smqVar = draVar.g;
                ufuVar.s(smqVar.a, 12);
                ufuVar.s(smqVar.b, 13);
                Double d5 = smqVar.c;
                if (d5 == null) {
                    ufuVar.t(14);
                } else {
                    ufuVar.s(d5.doubleValue(), 14);
                }
                ufuVar.p(15, j8);
                break;
            case 9:
                gra graVar = (gra) obj;
                ufuVar.getClass();
                graVar.getClass();
                long j9 = graVar.a;
                ufuVar.p(1, j9);
                ufuVar.I(2, graVar.b);
                ufuVar.p(3, graVar.c);
                ufuVar.p(4, j9);
                break;
            case 10:
                wqa wqaVar = (wqa) obj;
                ufuVar.getClass();
                wqaVar.getClass();
                long j10 = wqaVar.a;
                ufuVar.p(1, j10);
                ufuVar.I(2, wqaVar.b);
                ufuVar.s(wqaVar.c, 3);
                ufuVar.s(wqaVar.d, 4);
                ufuVar.s(wqaVar.e, 5);
                String str22 = wqaVar.f;
                if (str22 == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.I(6, str22);
                }
                ufuVar.p(7, j10);
                break;
            case 11:
                yqa yqaVar = (yqa) obj;
                ufuVar.getClass();
                yqaVar.getClass();
                long j11 = yqaVar.a;
                ufuVar.p(1, j11);
                ufuVar.p(2, yqaVar.b);
                ufuVar.I(3, yqaVar.c);
                ufuVar.I(4, yqaVar.d);
                ufuVar.p(5, yqaVar.e ? 1L : 0L);
                Integer num = yqaVar.f;
                if (num == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.p(6, num.intValue());
                }
                ufuVar.p(7, j11);
                break;
            case 12:
                zqa zqaVar = (zqa) obj;
                ufuVar.getClass();
                zqaVar.getClass();
                long j12 = zqaVar.a;
                ufuVar.p(1, j12);
                ufuVar.p(2, zqaVar.b);
                ufuVar.p(3, zqaVar.c);
                ufuVar.p(4, j12);
                break;
            case 13:
                fc8 fc8Var = (fc8) obj;
                ufuVar.getClass();
                fc8Var.getClass();
                long j13 = fc8Var.a;
                ufuVar.p(1, j13);
                ufuVar.I(2, fc8Var.b);
                ufuVar.I(3, fc8Var.c);
                ufuVar.I(4, fc8Var.d);
                ufuVar.I(5, fc8Var.e);
                ufuVar.I(6, fc8Var.f);
                ufuVar.I(7, fc8Var.g);
                ufuVar.p(8, fc8Var.h);
                ufuVar.p(9, fc8Var.i);
                ufuVar.p(10, j13);
                break;
            case 14:
                uri uriVar = (uri) obj;
                ufuVar.getClass();
                uriVar.getClass();
                ufuVar.p(1, uriVar.getId());
                break;
            case 15:
                uri uriVar2 = (uri) obj;
                ufuVar.getClass();
                uriVar2.getClass();
                ufuVar.p(1, uriVar2.getId());
                ufuVar.I(2, uriVar2.getDataUid());
                Long remoteId = uriVar2.getRemoteId();
                if (remoteId == null) {
                    ufuVar.t(3);
                } else {
                    ufuVar.p(3, remoteId.longValue());
                }
                Long mapRemoteId = uriVar2.getMapRemoteId();
                if (mapRemoteId == null) {
                    ufuVar.t(4);
                } else {
                    ufuVar.p(4, mapRemoteId.longValue());
                }
                ufuVar.I(5, uriVar2.getStartTime());
                String endTime = uriVar2.getEndTime();
                if (endTime == null) {
                    ufuVar.t(6);
                } else {
                    ufuVar.I(6, endTime);
                }
                String timeMarkedSafe = uriVar2.getTimeMarkedSafe();
                if (timeMarkedSafe == null) {
                    ufuVar.t(7);
                } else {
                    ufuVar.I(7, timeMarkedSafe);
                }
                ufuVar.I(8, uriVar2.getActivityUid());
                String sessionUrl = uriVar2.getSessionUrl();
                if (sessionUrl == null) {
                    ufuVar.t(9);
                } else {
                    ufuVar.I(9, sessionUrl);
                }
                ufuVar.p(10, uriVar2.getId());
                break;
            case 16:
                u5k u5kVar = (u5k) obj;
                ufuVar.getClass();
                u5kVar.getClass();
                ufuVar.p(1, u5kVar.getId());
                break;
            case 17:
                hht hhtVar2 = (hht) obj;
                ufuVar.getClass();
                hhtVar2.getClass();
                ufuVar.p(1, hhtVar2.a);
                break;
            case 18:
                hra hraVar = (hra) obj;
                ufuVar.getClass();
                hraVar.getClass();
                ufuVar.p(1, hraVar.getId());
                break;
            case 19:
                unt untVar = (unt) obj;
                ufuVar.getClass();
                untVar.getClass();
                ufuVar.p(1, untVar.getId());
                break;
            default:
                xnt xntVar = (xnt) obj;
                ufuVar.getClass();
                xntVar.getClass();
                ufuVar.p(1, xntVar.getId());
                break;
        }
    }

    @Override // defpackage.zi3
    public final String t() {
        switch (this.l) {
            case 0:
                return "DELETE FROM `table_reviews` WHERE `local_id` = ?";
            case 1:
                return "UPDATE OR ABORT `MAP_LAYER_DOWNLOAD_METADATA` SET `mapLocalId` = ?,`mapDownloadedTimestamp` = ?,`lastViewedTimestamp` = ?,`styleUID` = ? WHERE `mapLocalId` = ? AND `styleUID` = ?";
            case 2:
                return "UPDATE `table_area` SET `areaId` = ?,`name` = ?,`mapboxDownloadRegionKey` = ?,`areaBoundaryGeometry` = ?,`mapResolutionCategory` = ?,`layer` = ? WHERE `areaId` = ?";
            case 3:
                return "UPDATE `table_landmark_lens_poi` SET `_rowId` = ?,`canonical_landmark_lens_poi_id` = ?,`name` = ?,`subType` = ?,`typeLabel` = ?,`popularity` = ?,`hasProfilePhoto` = ?,`category` = ?,`locationLabel` = ?,`latitude` = ?,`longitude` = ?,`altitude` = ? WHERE `_rowId` = ?";
            case 4:
                return "UPDATE `table_observation` SET `local_id` = ?,`canonical_id` = ?,`default_name` = ?,`image_file_name` = ?,`image_file_name_compressed` = ?,`datetime_millis` = ?,`trail_id` = ?,`name` = ?,`rating` = ?,`difficulty` = ?,`distance_meters` = ?,`latitude` = ?,`longitude` = ?,`elevation` = ?,`created_at_millis` = ?,`status` = ? WHERE `local_id` = ?";
            case 5:
                return "UPDATE `table_observation_suggestion` SET `local_id` = ?,`canonical_suggestion_id` = ?,`observation_local_id` = ?,`probability` = ?,`display_name` = ?,`sub_title` = ?,`text` = ?,`citation` = ?,`citation_source` = ?,`family` = ?,`genus` = ?,`title` = ?,`description` = ?,`descriptionInRequestedLanguage` = ? WHERE `local_id` = ?";
            case 6:
                return "UPDATE `table_observation_suggestion_image` SET `local_id` = ?,`observation_suggestion_local_id` = ?,`url` = ?,`citation` = ?,`citation_source` = ? WHERE `local_id` = ?";
            case 7:
                return "UPDATE `table_observation_stats` SET `id` = ?,`sightings` = ?,`species` = ? WHERE `id` = ?";
            case 8:
                return "UPDATE `table_poi` SET `_rowId` = ?,`canonical_poi_id` = ?,`name` = ?,`poiType` = ?,`poiTypeLabel` = ?,`popularity` = ?,`hasProfilePhoto` = ?,`category` = ?,`locationLabel` = ?,`descriptionText` = ?,`descriptionAttribution` = ?,`latitude` = ?,`longitude` = ?,`altitude` = ? WHERE `_rowId` = ?";
            case 9:
                return "UPDATE `table_remote_key` SET `id` = ?,`next_page` = ?,`last_updated_millis` = ? WHERE `id` = ?";
            case 10:
                return "UPDATE `table_park_bounds` SET `park_canonical_id` = ?,`name` = ?,`latitude` = ?,`longitude` = ?,`radius` = ?,`asset_name` = ? WHERE `park_canonical_id` = ?";
            case 11:
                return "UPDATE `table_park_stamp` SET `local_id` = ?,`park_canonical_id` = ?,`park_name` = ?,`asset_name` = ?,`visited` = ?,`share_asset_order` = ? WHERE `local_id` = ?";
            case 12:
                return "UPDATE `table_park_stamp_activity` SET `local_id` = ?,`park_canonical_id` = ?,`activity_map_id` = ? WHERE `local_id` = ?";
            case 13:
                return "UPDATE `table_area_download_request` SET `_rowId` = ?,`areaName` = ?,`areaBoundaryGeometry` = ?,`mapResolutionCategory` = ?,`workerId` = ?,`layer` = ?,`downloadStatus` = ?,`attempts` = ?,`expirationTimestamp` = ? WHERE `_rowId` = ?";
            case 14:
                return "DELETE FROM `lifelines` WHERE `id` = ?";
            case 15:
                return "UPDATE OR ABORT `lifelines` SET `id` = ?,`dataUid` = ?,`remoteId` = ?,`mapRemoteId` = ?,`startTime` = ?,`endTime` = ?,`timeMarkedSafe` = ?,`activityUid` = ?,`sessionUrl` = ? WHERE `id` = ?";
            case 16:
                return "DELETE FROM `MapObstacle` WHERE `id` = ?";
            case 17:
                return "DELETE FROM `table_reviews` WHERE `local_id` = ?";
            case 18:
                return "DELETE FROM `ReviewDifficultyReason` WHERE `id` = ?";
            case 19:
                return "DELETE FROM `ReviewParkingCondition` WHERE `id` = ?";
            default:
                return "DELETE FROM `ReviewRatingReason` WHERE `id` = ?";
        }
    }

    public /* synthetic */ za5(byte b) {
        this.l = b;
    }
}
