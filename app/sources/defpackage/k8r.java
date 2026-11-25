package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k8r implements qle {
    public final mt10 a;
    public final ba20 b;
    public final sfk c;
    public final jpi d;
    public final z420 e;
    public final to6 f;
    public final io6 g;
    public final s0o h;
    public final s5k i;
    public final io6 j;

    public k8r(mt10 mt10Var, ba20 ba20Var, sfk sfkVar, jpi jpiVar, z420 z420Var, to6 to6Var, io6 io6Var, s0o s0oVar, s5k s5kVar, io6 io6Var2) {
        mt10Var.getClass();
        ba20Var.getClass();
        sfkVar.getClass();
        jpiVar.getClass();
        z420Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        s0oVar.getClass();
        s5kVar.getClass();
        io6Var2.getClass();
        this.a = mt10Var;
        this.b = ba20Var;
        this.c = sfkVar;
        this.d = jpiVar;
        this.e = z420Var;
        this.f = to6Var;
        this.g = io6Var;
        this.h = s0oVar;
        this.i = s5kVar;
        this.j = io6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (i(r7, r8, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.b40 r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.z7r
            if (r0 == 0) goto L13
            r0 = r8
            z7r r0 = (defpackage.z7r) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            z7r r0 = new z7r
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r8)
            goto L72
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            b40 r7 = r0.h
            defpackage.hzg.W(r8)
            goto L5d
        L37:
            defpackage.hzg.W(r8)
            java.lang.String r8 = "PrivacyPreferenceWorker"
            java.lang.String r2 = "defaultMapOrRecordingPrivacyLevel"
            defpackage.y.e(r8, r2)
            java.lang.String r8 = r7.getPresentationType()
            java.lang.String r2 = "track"
            boolean r8 = kotlin.jvm.internal.Intrinsics.f(r8, r2)
            if (r8 == 0) goto L50
            com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType$RecordingsDefault r8 = com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType.RecordingsDefault.INSTANCE
            goto L52
        L50:
            com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType$MapsDefault r8 = com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType.MapsDefault.INSTANCE
        L52:
            r0.h = r7
            r0.k = r4
            java.lang.Object r8 = r6.f(r8, r0)
            if (r8 != r1) goto L5d
            goto L71
        L5d:
            s7r r8 = (defpackage.s7r) r8
            com.alltrails.alltrails.community.service.privacy.a r8 = r8.a()
            com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType r7 = defpackage.i50.getPrivacyType(r7)
            r0.h = r5
            r0.k = r3
            java.lang.Object r6 = r6.i(r7, r8, r0)
            if (r6 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8r.a(b40, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0124  */
    /* JADX WARN: Code duplicated, block: B:42:0x013d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        a8r a8rVar;
        Map linkedHashMap;
        PrivacyPreferenceType.CommunityFollowerRequests communityFollowerRequests;
        Map map;
        PrivacyPreferenceType.YourCommunity yourCommunity;
        Map map2;
        PrivacyPreferenceType.CompletedTrailsDefault completedTrailsDefault;
        Map map3;
        PrivacyPreferenceType.RecordingsDefault recordingsDefault;
        Map map4;
        PrivacyPreferenceType.MapsDefault mapsDefault;
        Map map5;
        PrivacyPreferenceType.ListsDefault listsDefault;
        Map map6;
        PrivacyPreferenceType.WaypointsDefault waypointsDefault;
        Object objF;
        PrivacyPreferenceType.WaypointsDefault waypointsDefault2;
        Map map7;
        Map map8;
        if (yk6Var instanceof a8r) {
            a8rVar = (a8r) yk6Var;
            int i = a8rVar.m;
            if ((i & Level.ALL_INT) != 0) {
                a8rVar.m = i - Level.ALL_INT;
            } else {
                a8rVar = new a8r(this, yk6Var);
            }
        } else {
            a8rVar = new a8r(this, yk6Var);
        }
        Object objF2 = a8rVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        switch (a8rVar.m) {
            case 0:
                hzg.W(objF2);
                y.e("PrivacyPreferenceWorker", "getAllDefaultPreferences()");
                linkedHashMap = new LinkedHashMap();
                communityFollowerRequests = PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE;
                a8rVar.h = linkedHashMap;
                a8rVar.i = linkedHashMap;
                a8rVar.j = communityFollowerRequests;
                a8rVar.m = 1;
                objF2 = f(communityFollowerRequests, a8rVar);
                if (objF2 != obj) {
                    map = linkedHashMap;
                    linkedHashMap.put(communityFollowerRequests, objF2);
                    yourCommunity = PrivacyPreferenceType.YourCommunity.INSTANCE;
                    Map map9 = map;
                    a8rVar.h = map9;
                    a8rVar.i = map9;
                    a8rVar.j = yourCommunity;
                    a8rVar.m = 2;
                    objF2 = f(yourCommunity, a8rVar);
                    if (objF2 != obj) {
                        map2 = map;
                        map2.put(yourCommunity, objF2);
                        completedTrailsDefault = PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE;
                        Map map10 = map;
                        a8rVar.h = map10;
                        a8rVar.i = map10;
                        a8rVar.j = completedTrailsDefault;
                        a8rVar.m = 3;
                        objF2 = f(completedTrailsDefault, a8rVar);
                        if (objF2 != obj) {
                            map3 = map;
                            map3.put(completedTrailsDefault, objF2);
                            recordingsDefault = PrivacyPreferenceType.RecordingsDefault.INSTANCE;
                            Map map11 = map;
                            a8rVar.h = map11;
                            a8rVar.i = map11;
                            a8rVar.j = recordingsDefault;
                            a8rVar.m = 4;
                            objF2 = f(recordingsDefault, a8rVar);
                            if (objF2 != obj) {
                                map4 = map;
                                map4.put(recordingsDefault, objF2);
                                mapsDefault = PrivacyPreferenceType.MapsDefault.INSTANCE;
                                Map map12 = map;
                                a8rVar.h = map12;
                                a8rVar.i = map12;
                                a8rVar.j = mapsDefault;
                                a8rVar.m = 5;
                                objF2 = f(mapsDefault, a8rVar);
                                if (objF2 != obj) {
                                    map5 = map;
                                    map5.put(mapsDefault, objF2);
                                    listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                                    Map map13 = map;
                                    a8rVar.h = map13;
                                    a8rVar.i = map13;
                                    a8rVar.j = listsDefault;
                                    a8rVar.m = 6;
                                    objF2 = f(listsDefault, a8rVar);
                                    if (objF2 != obj) {
                                        map6 = map;
                                        map6.put(listsDefault, objF2);
                                        waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                                        Map map14 = map;
                                        a8rVar.h = map14;
                                        a8rVar.i = map14;
                                        a8rVar.j = waypointsDefault;
                                        a8rVar.m = 7;
                                        objF = f(waypointsDefault, a8rVar);
                                        if (objF != obj) {
                                            objF2 = objF;
                                            waypointsDefault2 = waypointsDefault;
                                            map7 = map;
                                            map8 = map7;
                                            map8.put(waypointsDefault2, objF2);
                                            return map7;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                communityFollowerRequests = (PrivacyPreferenceType.CommunityFollowerRequests) a8rVar.j;
                linkedHashMap = a8rVar.i;
                map = a8rVar.h;
                hzg.W(objF2);
                linkedHashMap.put(communityFollowerRequests, objF2);
                yourCommunity = PrivacyPreferenceType.YourCommunity.INSTANCE;
                Map map15 = map;
                a8rVar.h = map15;
                a8rVar.i = map15;
                a8rVar.j = yourCommunity;
                a8rVar.m = 2;
                objF2 = f(yourCommunity, a8rVar);
                if (objF2 != obj) {
                    map2 = map;
                    map2.put(yourCommunity, objF2);
                    completedTrailsDefault = PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE;
                    Map map16 = map;
                    a8rVar.h = map16;
                    a8rVar.i = map16;
                    a8rVar.j = completedTrailsDefault;
                    a8rVar.m = 3;
                    objF2 = f(completedTrailsDefault, a8rVar);
                    if (objF2 != obj) {
                        map3 = map;
                        map3.put(completedTrailsDefault, objF2);
                        recordingsDefault = PrivacyPreferenceType.RecordingsDefault.INSTANCE;
                        Map map17 = map;
                        a8rVar.h = map17;
                        a8rVar.i = map17;
                        a8rVar.j = recordingsDefault;
                        a8rVar.m = 4;
                        objF2 = f(recordingsDefault, a8rVar);
                        if (objF2 != obj) {
                            map4 = map;
                            map4.put(recordingsDefault, objF2);
                            mapsDefault = PrivacyPreferenceType.MapsDefault.INSTANCE;
                            Map map18 = map;
                            a8rVar.h = map18;
                            a8rVar.i = map18;
                            a8rVar.j = mapsDefault;
                            a8rVar.m = 5;
                            objF2 = f(mapsDefault, a8rVar);
                            if (objF2 != obj) {
                                map5 = map;
                                map5.put(mapsDefault, objF2);
                                listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                                Map map19 = map;
                                a8rVar.h = map19;
                                a8rVar.i = map19;
                                a8rVar.j = listsDefault;
                                a8rVar.m = 6;
                                objF2 = f(listsDefault, a8rVar);
                                if (objF2 != obj) {
                                    map6 = map;
                                    map6.put(listsDefault, objF2);
                                    waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                                    Map map110 = map;
                                    a8rVar.h = map110;
                                    a8rVar.i = map110;
                                    a8rVar.j = waypointsDefault;
                                    a8rVar.m = 7;
                                    objF = f(waypointsDefault, a8rVar);
                                    if (objF != obj) {
                                        objF2 = objF;
                                        waypointsDefault2 = waypointsDefault;
                                        map7 = map;
                                        map8 = map7;
                                        map8.put(waypointsDefault2, objF2);
                                        return map7;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            case 2:
                yourCommunity = (PrivacyPreferenceType.YourCommunity) a8rVar.j;
                map2 = a8rVar.i;
                map = a8rVar.h;
                hzg.W(objF2);
                map2.put(yourCommunity, objF2);
                completedTrailsDefault = PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE;
                Map map111 = map;
                a8rVar.h = map111;
                a8rVar.i = map111;
                a8rVar.j = completedTrailsDefault;
                a8rVar.m = 3;
                objF2 = f(completedTrailsDefault, a8rVar);
                if (objF2 != obj) {
                    map3 = map;
                    map3.put(completedTrailsDefault, objF2);
                    recordingsDefault = PrivacyPreferenceType.RecordingsDefault.INSTANCE;
                    Map map112 = map;
                    a8rVar.h = map112;
                    a8rVar.i = map112;
                    a8rVar.j = recordingsDefault;
                    a8rVar.m = 4;
                    objF2 = f(recordingsDefault, a8rVar);
                    if (objF2 != obj) {
                        map4 = map;
                        map4.put(recordingsDefault, objF2);
                        mapsDefault = PrivacyPreferenceType.MapsDefault.INSTANCE;
                        Map map113 = map;
                        a8rVar.h = map113;
                        a8rVar.i = map113;
                        a8rVar.j = mapsDefault;
                        a8rVar.m = 5;
                        objF2 = f(mapsDefault, a8rVar);
                        if (objF2 != obj) {
                            map5 = map;
                            map5.put(mapsDefault, objF2);
                            listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                            Map map114 = map;
                            a8rVar.h = map114;
                            a8rVar.i = map114;
                            a8rVar.j = listsDefault;
                            a8rVar.m = 6;
                            objF2 = f(listsDefault, a8rVar);
                            if (objF2 != obj) {
                                map6 = map;
                                map6.put(listsDefault, objF2);
                                waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                                Map map115 = map;
                                a8rVar.h = map115;
                                a8rVar.i = map115;
                                a8rVar.j = waypointsDefault;
                                a8rVar.m = 7;
                                objF = f(waypointsDefault, a8rVar);
                                if (objF != obj) {
                                    objF2 = objF;
                                    waypointsDefault2 = waypointsDefault;
                                    map7 = map;
                                    map8 = map7;
                                    map8.put(waypointsDefault2, objF2);
                                    return map7;
                                }
                            }
                        }
                    }
                }
                return obj;
            case 3:
                completedTrailsDefault = (PrivacyPreferenceType.CompletedTrailsDefault) a8rVar.j;
                map3 = a8rVar.i;
                map = a8rVar.h;
                hzg.W(objF2);
                map3.put(completedTrailsDefault, objF2);
                recordingsDefault = PrivacyPreferenceType.RecordingsDefault.INSTANCE;
                Map map116 = map;
                a8rVar.h = map116;
                a8rVar.i = map116;
                a8rVar.j = recordingsDefault;
                a8rVar.m = 4;
                objF2 = f(recordingsDefault, a8rVar);
                if (objF2 != obj) {
                    map4 = map;
                    map4.put(recordingsDefault, objF2);
                    mapsDefault = PrivacyPreferenceType.MapsDefault.INSTANCE;
                    Map map117 = map;
                    a8rVar.h = map117;
                    a8rVar.i = map117;
                    a8rVar.j = mapsDefault;
                    a8rVar.m = 5;
                    objF2 = f(mapsDefault, a8rVar);
                    if (objF2 != obj) {
                        map5 = map;
                        map5.put(mapsDefault, objF2);
                        listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                        Map map118 = map;
                        a8rVar.h = map118;
                        a8rVar.i = map118;
                        a8rVar.j = listsDefault;
                        a8rVar.m = 6;
                        objF2 = f(listsDefault, a8rVar);
                        if (objF2 != obj) {
                            map6 = map;
                            map6.put(listsDefault, objF2);
                            waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                            Map map119 = map;
                            a8rVar.h = map119;
                            a8rVar.i = map119;
                            a8rVar.j = waypointsDefault;
                            a8rVar.m = 7;
                            objF = f(waypointsDefault, a8rVar);
                            if (objF != obj) {
                                objF2 = objF;
                                waypointsDefault2 = waypointsDefault;
                                map7 = map;
                                map8 = map7;
                                map8.put(waypointsDefault2, objF2);
                                return map7;
                            }
                        }
                    }
                }
                return obj;
            case 4:
                recordingsDefault = (PrivacyPreferenceType.RecordingsDefault) a8rVar.j;
                map4 = a8rVar.i;
                map = a8rVar.h;
                hzg.W(objF2);
                map4.put(recordingsDefault, objF2);
                mapsDefault = PrivacyPreferenceType.MapsDefault.INSTANCE;
                Map map1110 = map;
                a8rVar.h = map1110;
                a8rVar.i = map1110;
                a8rVar.j = mapsDefault;
                a8rVar.m = 5;
                objF2 = f(mapsDefault, a8rVar);
                if (objF2 != obj) {
                    map5 = map;
                    map5.put(mapsDefault, objF2);
                    listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                    Map map1111 = map;
                    a8rVar.h = map1111;
                    a8rVar.i = map1111;
                    a8rVar.j = listsDefault;
                    a8rVar.m = 6;
                    objF2 = f(listsDefault, a8rVar);
                    if (objF2 != obj) {
                        map6 = map;
                        map6.put(listsDefault, objF2);
                        waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                        Map map1112 = map;
                        a8rVar.h = map1112;
                        a8rVar.i = map1112;
                        a8rVar.j = waypointsDefault;
                        a8rVar.m = 7;
                        objF = f(waypointsDefault, a8rVar);
                        if (objF != obj) {
                            objF2 = objF;
                            waypointsDefault2 = waypointsDefault;
                            map7 = map;
                            map8 = map7;
                            map8.put(waypointsDefault2, objF2);
                            return map7;
                        }
                    }
                }
                return obj;
            case 5:
                mapsDefault = (PrivacyPreferenceType.MapsDefault) a8rVar.j;
                map5 = a8rVar.i;
                map = a8rVar.h;
                hzg.W(objF2);
                map5.put(mapsDefault, objF2);
                listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                Map map1113 = map;
                a8rVar.h = map1113;
                a8rVar.i = map1113;
                a8rVar.j = listsDefault;
                a8rVar.m = 6;
                objF2 = f(listsDefault, a8rVar);
                if (objF2 != obj) {
                    map6 = map;
                    map6.put(listsDefault, objF2);
                    waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                    Map map1114 = map;
                    a8rVar.h = map1114;
                    a8rVar.i = map1114;
                    a8rVar.j = waypointsDefault;
                    a8rVar.m = 7;
                    objF = f(waypointsDefault, a8rVar);
                    if (objF != obj) {
                        objF2 = objF;
                        waypointsDefault2 = waypointsDefault;
                        map7 = map;
                        map8 = map7;
                        map8.put(waypointsDefault2, objF2);
                        return map7;
                    }
                }
                return obj;
            case 6:
                listsDefault = (PrivacyPreferenceType.ListsDefault) a8rVar.j;
                map6 = a8rVar.i;
                map = a8rVar.h;
                hzg.W(objF2);
                map6.put(listsDefault, objF2);
                waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                Map map1115 = map;
                a8rVar.h = map1115;
                a8rVar.i = map1115;
                a8rVar.j = waypointsDefault;
                a8rVar.m = 7;
                objF = f(waypointsDefault, a8rVar);
                if (objF != obj) {
                    objF2 = objF;
                    waypointsDefault2 = waypointsDefault;
                    map7 = map;
                    map8 = map7;
                    map8.put(waypointsDefault2, objF2);
                    return map7;
                }
                return obj;
            case 7:
                waypointsDefault2 = (PrivacyPreferenceType.WaypointsDefault) a8rVar.j;
                map8 = a8rVar.i;
                map7 = a8rVar.h;
                hzg.W(objF2);
                map8.put(waypointsDefault2, objF2);
                return map7;
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(yk6 yk6Var) {
        b8r b8rVar;
        if (yk6Var instanceof b8r) {
            b8rVar = (b8r) yk6Var;
            int i = b8rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b8rVar.j = i - Level.ALL_INT;
            } else {
                b8rVar = new b8r(this, yk6Var);
            }
        } else {
            b8rVar = new b8r(this, yk6Var);
        }
        Object objF = b8rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b8rVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            PrivacyPreferenceType privacyPreferenceType = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
            b8rVar.j = 1;
            objF = f(privacyPreferenceType, b8rVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return ((s7r) objF).a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Serializable d(PrivacyPreferenceType.List list, yk6 yk6Var) {
        c8r c8rVar;
        if (yk6Var instanceof c8r) {
            c8rVar = (c8r) yk6Var;
            int i = c8rVar.k;
            if ((i & Level.ALL_INT) != 0) {
                c8rVar.k = i - Level.ALL_INT;
            } else {
                c8rVar = new c8r(this, yk6Var);
            }
        } else {
            c8rVar = new c8r(this, yk6Var);
        }
        Object objK0 = c8rVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c8rVar.k;
        Object[] objArr = 0;
        if (i2 == 0) {
            hzg.W(objK0);
            long localId = list.getLocalId();
            c8rVar.h = list;
            c8rVar.k = 1;
            jpi jpiVar = this.d;
            objK0 = ln1.K0(jpiVar.A, new lv8(jpiVar, localId, objArr == true ? 1 : 0, (byte) 5), c8rVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = c8rVar.h;
            hzg.W(objK0);
        }
        a aVar = (a) objK0;
        y.e("PrivacyPreferenceWorker", "getListLevelFromType: " + list + ". privacy level (" + (aVar != null ? l7r.a(aVar) : null));
        return aVar == null ? a.d.INSTANCE : aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, boolean z, yk6 yk6Var) {
        d8r d8rVar;
        if (yk6Var instanceof d8r) {
            d8rVar = (d8r) yk6Var;
            int i = d8rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d8rVar.j = i - Level.ALL_INT;
            } else {
                d8rVar = new d8r(this, yk6Var);
            }
        } else {
            d8rVar = new d8r(this, yk6Var);
        }
        Object objK0 = d8rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d8rVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            e8r e8rVar = new e8r(z, this, j, null);
            d8rVar.j = 1;
            objK0 = ln1.K0(this.j, e8rVar, d8rVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        objK0.getClass();
        return objK0;
    }

    public final Object f(PrivacyPreferenceType privacyPreferenceType, yk6 yk6Var) {
        return ln1.K0(this.g, new f8r(privacyPreferenceType, this, (Continuation) null), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable g(long j, yk6 yk6Var) {
        g8r g8rVar;
        if (yk6Var instanceof g8r) {
            g8rVar = (g8r) yk6Var;
            int i = g8rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g8rVar.j = i - Level.ALL_INT;
            } else {
                g8rVar = new g8r(this, yk6Var);
            }
        } else {
            g8rVar = new g8r(this, yk6Var);
        }
        Object objF = g8rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g8rVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            PrivacyPreferenceType recording = new PrivacyPreferenceType.Recording(j);
            g8rVar.j = 1;
            objF = f(recording, g8rVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return ((s7r) objF).a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        if (r11 == r1) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable h(com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType r10, defpackage.yk6 r11) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8r.h(com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType, yk6):java.io.Serializable");
    }

    public final Object i(PrivacyPreferenceType privacyPreferenceType, a aVar, yk6 yk6Var) {
        Object objK0 = ln1.K0(this.g, new i8r(privacyPreferenceType, aVar, this, null), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final de5 j(PrivacyPreferenceType privacyPreferenceType, a aVar) {
        privacyPreferenceType.getClass();
        aVar.getClass();
        return o41.S(this.j, new j8r(this, privacyPreferenceType, aVar, null, (byte) 0));
    }
}
