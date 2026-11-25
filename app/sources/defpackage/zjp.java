package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zjp implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zjp(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final Object b(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        String str = (String) pair.b;
        vhl vhlVar = (vhl) pair.c;
        brw brwVar = (brw) this.c;
        brwVar.c.add(ln1.f0(brwVar.a, null, null, new djq((Object) vhlVar, (Object) str, this.d, (Object) brwVar, (Continuation) null, (byte) 20), 3));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object d(Object obj, Continuation continuation) {
        i3x i3xVar;
        if (continuation instanceof i3x) {
            i3xVar = (i3x) continuation;
            int i = i3xVar.i;
            if ((i & Level.ALL_INT) != 0) {
                i3xVar.i = i - Level.ALL_INT;
            } else {
                i3xVar = new i3x(this, continuation);
            }
        } else {
            i3xVar = new i3x(this, continuation);
        }
        Object obj2 = i3xVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i3xVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            on9 on9Var = (on9) obj;
            tfj.i(((j3x) this.d).a.a(), "StartAreaTileDownloadUseCase", on9Var.toString(), null, 12);
            boolean zEquals = on9Var.equals(dn9.a);
            Object e3xVar = d3x.a;
            if (!zEquals) {
                if (on9Var instanceof en9) {
                    e3xVar = c3x.a;
                } else if (!(on9Var instanceof hn9)) {
                    if (!(on9Var instanceof jn9)) {
                        k530.a();
                        return null;
                    }
                    e3xVar = new e3x(gmk.b(((jn9) on9Var).a * 100.0f));
                }
            }
            i3xVar.i = 1;
            if (addVar.emit(e3xVar, i3xVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object e(Object obj, Continuation continuation) {
        y3x y3xVar;
        if (continuation instanceof y3x) {
            y3xVar = (y3x) continuation;
            int i = y3xVar.i;
            if ((i & Level.ALL_INT) != 0) {
                y3xVar.i = i - Level.ALL_INT;
            } else {
                y3xVar = new y3x(this, continuation);
            }
        } else {
            y3xVar = new y3x(this, continuation);
        }
        Object obj2 = y3xVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y3xVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            if (Intrinsics.f(((Pair) obj).b, (ogk) this.d)) {
                y3xVar.i = 1;
                if (addVar.emit(obj, y3xVar) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r7.emit(r9, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ypx
            if (r0 == 0) goto L13
            r0 = r9
            ypx r0 = (defpackage.ypx) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            ypx r0 = new ypx
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r9)
            goto L5d
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L31:
            add r7 = r0.j
            defpackage.hzg.W(r9)
            goto L52
        L37:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r7.c
            add r9 = (defpackage.add) r9
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r7 = r7.d
            k3l r7 = (defpackage.k3l) r7
            r0.j = r9
            r0.i = r4
            java.lang.Object r7 = r7.K(r8, r0)
            if (r7 != r1) goto L4f
            goto L5c
        L4f:
            r6 = r9
            r9 = r7
            r7 = r6
        L52:
            r0.j = r5
            r0.i = r3
            java.lang.Object r7 = r7.emit(r9, r0)
            if (r7 != r1) goto L5d
        L5c:
            return r1
        L5d:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zjp.f(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object g(Object obj, Continuation continuation) {
        btx btxVar;
        if (continuation instanceof btx) {
            btxVar = (btx) continuation;
            int i = btxVar.i;
            if ((i & Level.ALL_INT) != 0) {
                btxVar.i = i - Level.ALL_INT;
            } else {
                btxVar = new btx(this, continuation);
            }
        } else {
            btxVar = new btx(this, continuation);
        }
        Object obj2 = btxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = btxVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            Boolean boolValueOf = Boolean.valueOf(((Set) obj).contains((EmbeddedUpsell) this.d));
            btxVar.i = 1;
            if (addVar.emit(boolValueOf, btxVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object h(Object obj, Continuation continuation) {
        v0y v0yVar;
        Object a1yVar;
        int i;
        if (continuation instanceof v0y) {
            v0yVar = (v0y) continuation;
            int i2 = v0yVar.i;
            if ((i2 & Level.ALL_INT) != 0) {
                v0yVar.i = i2 - Level.ALL_INT;
            } else {
                v0yVar = new v0y(this, continuation);
            }
        } else {
            v0yVar = new v0y(this, continuation);
        }
        Object obj2 = v0yVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = v0yVar.i;
        if (i3 == 0) {
            hzg.W(obj2);
            add addVar = (add) this.c;
            ezx ezxVar = (ezx) obj;
            w0y w0yVar = (w0y) this.d;
            DateTimeFormatter dateTimeFormatter = w0y.c;
            w0yVar.getClass();
            if (ezxVar == null || ezxVar.c == null) {
                a1yVar = b1y.a;
            } else {
                azx azxVar = ezxVar.a;
                String str = Instant.ofEpochMilli(ezxVar.b).atZone(ZoneId.systemDefault()).format(w0y.c.withLocale(Locale.getDefault()));
                str.getClass();
                if (azxVar instanceof zyx) {
                    a1yVar = new z0y(R.string.sync_status_failed_network, str, false);
                } else {
                    if (!(azxVar instanceof yyx)) {
                        k530.a();
                        return null;
                    }
                    yyx yyxVar = (yyx) azxVar;
                    dzx dzxVar = yyxVar.b;
                    if (dzxVar != null) {
                        switch (t0y.a[dzxVar.a.ordinal()]) {
                            case 1:
                                i = R.string.sync_status_failed_lists;
                                break;
                            case 2:
                            case 3:
                            case 4:
                                i = R.string.sync_status_failed_maps;
                                break;
                            case 5:
                                i = R.string.sync_status_failed_reviews;
                                break;
                            case 6:
                                i = R.string.sync_status_failed_live_share;
                                break;
                            case 7:
                                i = R.string.sync_status_failed_trail_photos;
                                break;
                            case 8:
                                i = R.string.sync_status_failed_account;
                                break;
                            case 9:
                                i = R.string.sync_status_failed_generic;
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                        a1yVar = new z0y(i, str, yyxVar.d == czx.NOT_RUN);
                    } else if (yyxVar.c) {
                        a1yVar = new d1y(str);
                    } else {
                        a1yVar = yyxVar.e ? new a1y(str) : new c1y(str);
                    }
                }
            }
            v0yVar.i = 1;
            if (addVar.emit(a1yVar, v0yVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }

    private final Object i(Object obj, Continuation continuation) {
        if (Intrinsics.f((q8y) obj, o8y.a)) {
            ln1.f0((to6) this.c, null, null, new egt((s6w) this.d, null, (byte) 24), 3);
        }
        return Unit.a;
    }

    private final Object j(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        String str = (String) pair.b;
        vhl vhlVar = (vhl) pair.c;
        mhy mhyVar = (mhy) this.c;
        mhyVar.d.add(ln1.f0(mhyVar.c, null, null, new lhy(vhlVar, str, (MapboxMap) this.d, null, (byte) 0), 3));
        return Unit.a;
    }

    private final Object k(Object obj, Continuation continuation) {
        Value value = (Value) obj;
        StringBuilder sb = new StringBuilder("settingProperty: name=");
        String str = (String) this.c;
        sb.append(str);
        sb.append(", value=");
        sb.append(value);
        sb.append(" ...");
        MapboxLogger.logD("TerrainStateApplier", sb.toString());
        ((MapboxMap) this.d).setStyleTerrainProperty(str, value).onValue(new t82(str, value, (byte) 10)).onError(new t82(str, value, (byte) 11));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0249  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:144:0x0305  */
    /* JADX WARN: Code duplicated, block: B:229:0x047f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0514  */
    /* JADX WARN: Code duplicated, block: B:278:0x0562  */
    /* JADX WARN: Code duplicated, block: B:402:0x0881  */
    /* JADX WARN: Code duplicated, block: B:415:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:441:0x0934  */
    /* JADX WARN: Code duplicated, block: B:452:0x0971  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a9b  */
    /* JADX WARN: Code duplicated, block: B:523:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:530:0x0b23  */
    /* JADX WARN: Code duplicated, block: B:560:0x0bb8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v202 */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.time.Instant] */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v35, types: [nt] */
    /* JADX WARN: Type inference failed for: r16v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r16v2, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Throwable, lox] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Throwable, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x0305 -> B:145:0x0308). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x0327 -> B:149:0x032a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.add
    public final java.lang.Object emit(java.lang.Object r34, kotlin.coroutines.Continuation r35) {
        /*
            Method dump skipped, instruction units count: 3140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zjp.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
