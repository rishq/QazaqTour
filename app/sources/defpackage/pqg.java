package defpackage;

import android.content.res.Resources;
import android.location.Location;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import com.alltrails.shared.flexmap.android.models.FlexMapPadding$Dp;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pqg implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pqg(oil oilVar, nil nilVar) {
        this.b = (byte) 9;
        this.c = oilVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0226  */
    /* JADX WARN: Code duplicated, block: B:108:0x0237  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01db  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0202  */
    /* JADX WARN: Code duplicated, block: B:98:0x0207  */
    private final Object a(Object obj, Object obj2, Object obj3) {
        byte b;
        String strO;
        byte b2;
        String string;
        String strC0;
        byte b3;
        String strG;
        byte b4;
        String strC1;
        byte b5;
        Object obj4;
        String strC2;
        RecordingTelemetryFragment recordingTelemetryFragment = (RecordingTelemetryFragment) this.c;
        v2y v2yVar = recordingTelemetryFragment.C;
        nis nisVar = (nis) obj;
        nis nisVar2 = (nis) obj2;
        nis nisVar3 = (nis) obj3;
        nisVar.getClass();
        nisVar2.getClass();
        nisVar3.getClass();
        y.e("RecordingTelemetryFragment", "combineLatest - " + nisVar3);
        boolean z = nisVar2 instanceof mis;
        if (z) {
            b = 0;
        } else {
            b = nisVar2 instanceof lis ? (byte) 1 : (byte) -2;
        }
        if (b == 0) {
            Resources resources = recordingTelemetryFragment.getResources();
            Location location = (Location) ((mis) nisVar2).a;
            String str = (String) recordingTelemetryFragment.D.getValue();
            if (location == null) {
                strO = "";
            } else {
                Locale locale = Locale.US;
                strO = d6e.o(nn1.s(resources, location.getLatitude(), true, str), ", ", nn1.s(resources, location.getLongitude(), false, str));
            }
        } else {
            if (b != 1) {
                k530.a();
                return null;
            }
            strO = recordingTelemetryFragment.c0();
        }
        strO.getClass();
        if (Intrinsics.f(StringsKt.r0(strO).toString(), ",")) {
            strO = recordingTelemetryFragment.c0();
        }
        String string2 = recordingTelemetryFragment.getString(R.string.coordinates_label);
        string2.getClass();
        strO.getClass();
        jis jisVar = new jis(string2, strO, R.drawable.ic_denali_coordinates);
        if (z) {
            b2 = 0;
        } else {
            b2 = nisVar2 instanceof lis ? (byte) 1 : (byte) -2;
        }
        if (b2 == 0) {
            Object obj5 = ((mis) nisVar2).a;
            if (((Location) obj5).getBearing() == 0.0f) {
                strC0 = recordingTelemetryFragment.c0();
            } else {
                Resources resources2 = recordingTelemetryFragment.getResources();
                double bearing = ((Location) obj5).getBearing();
                if (bearing <= 90.0d) {
                    string = resources2.getString(R.string.quadrant_north_east);
                } else if (bearing <= 90.0d || bearing > 180.0d) {
                    string = (bearing <= 180.0d || bearing > 270.0d) ? resources2.getString(R.string.quadrant_north_west) : resources2.getString(R.string.quadrant_south_west);
                } else {
                    string = resources2.getString(R.string.quadrant_south_east);
                }
                Locale locale2 = Locale.US;
                strC0 = ((int) bearing) + "° " + string;
            }
        } else {
            if (b2 != 1) {
                k530.a();
                return null;
            }
            strC0 = recordingTelemetryFragment.c0();
        }
        String string3 = recordingTelemetryFragment.getString(R.string.bearing_label);
        string3.getClass();
        strC0.getClass();
        jis jisVar2 = new jis(string3, strC0, R.drawable.ic_denali_bearing);
        if (z) {
            b3 = 0;
        } else {
            b3 = nisVar2 instanceof lis ? (byte) 1 : (byte) -2;
        }
        cc10 cc10Var = ggg.a;
        q3l q3lVar = q3l.a;
        if (b3 == 0) {
            Object obj6 = ((mis) nisVar2).a;
            if (((Location) obj6).getAltitude() == 0.0d) {
                strG = recordingTelemetryFragment.c0();
            } else {
                cc10 cc10Var2 = ((Boolean) v2yVar.getValue()).booleanValue() ? q3lVar : cc10Var;
                Resources resources3 = recordingTelemetryFragment.getResources();
                resources3.getClass();
                strG = cc10Var2.g(resources3, ((Location) obj6).getAltitude(), bc10.WHOLE_NUMBER);
            }
            String string4 = recordingTelemetryFragment.getString(R.string.elevation_label);
            string4.getClass();
            jis jisVar3 = new jis(string4, strG, R.drawable.ic_denali_elevation);
            if (nisVar instanceof mis) {
                b4 = 0;
            } else if (nisVar instanceof lis) {
                b4 = 1;
            } else {
                b4 = -2;
            }
            if (b4 != 0) {
                strC1 = (String) ((mis) nisVar).a;
            } else {
                if (b4 == 1) {
                    k530.a();
                    return 0;
                }
                strC1 = recordingTelemetryFragment.c0();
            }
            String string5 = recordingTelemetryFragment.getString(R.string.battery_level_label);
            string5.getClass();
            jis jisVar4 = new jis(string5, strC1, R.drawable.ic_denali_battery);
            if (z) {
                b5 = 0;
            } else if (nisVar2 instanceof lis) {
                b5 = 1;
            } else {
                b5 = -2;
            }
            if (b5 != 0) {
                obj4 = ((mis) nisVar2).a;
                if (((Location) obj4).getAltitude() == 0.0d && ((Location) obj4).getBearing() != 0.0f) {
                    if (((Boolean) v2yVar.getValue()).booleanValue()) {
                        cc10Var = q3lVar;
                    }
                    Resources resources4 = recordingTelemetryFragment.getResources();
                    resources4.getClass();
                    strC2 = cc10Var.m(resources4, ((Location) obj4).getAccuracy(), bc10.WHOLE_NUMBER);
                } else {
                    strC2 = recordingTelemetryFragment.c0();
                }
            } else {
                if (b5 == 1) {
                    k530.a();
                    return r9;
                }
                strC2 = recordingTelemetryFragment.c0();
            }
            String string6 = recordingTelemetryFragment.getString(R.string.gps_accuracy_label);
            string6.getClass();
            return iz4.j(jisVar, jisVar2, jisVar3, jisVar4, new jis(string6, strC2, R.drawable.ic_denali_recenter));
        }
        if (b3 != 1) {
            k530.a();
            return null;
        }
        strG = recordingTelemetryFragment.c0();
        String string7 = recordingTelemetryFragment.getString(R.string.elevation_label);
        string7.getClass();
        jis jisVar5 = new jis(string7, strG, R.drawable.ic_denali_elevation);
        if (nisVar instanceof mis) {
            b4 = 0;
        } else if (nisVar instanceof lis) {
            b4 = 1;
        } else {
            b4 = -2;
        }
        if (b4 != 0) {
            strC1 = (String) ((mis) nisVar).a;
        } else {
            if (b4 == 1) {
                k530.a();
                return 0;
            }
            strC1 = recordingTelemetryFragment.c0();
        }
        String string8 = recordingTelemetryFragment.getString(R.string.battery_level_label);
        string8.getClass();
        jis jisVar6 = new jis(string8, strC1, R.drawable.ic_denali_battery);
        if (z) {
            b5 = 0;
        } else if (nisVar2 instanceof lis) {
            b5 = 1;
        } else {
            b5 = -2;
        }
        if (b5 != 0) {
            obj4 = ((mis) nisVar2).a;
            if (((Location) obj4).getAltitude() == 0.0d) {
                strC2 = recordingTelemetryFragment.c0();
            } else {
                if (((Boolean) v2yVar.getValue()).booleanValue()) {
                    cc10Var = q3lVar;
                }
                Resources resources5 = recordingTelemetryFragment.getResources();
                resources5.getClass();
                strC2 = cc10Var.m(resources5, ((Location) obj4).getAccuracy(), bc10.WHOLE_NUMBER);
            }
        } else {
            if (b5 == 1) {
                k530.a();
                return r9;
            }
            strC2 = recordingTelemetryFragment.c0();
        }
        String string9 = recordingTelemetryFragment.getString(R.string.gps_accuracy_label);
        string9.getClass();
        return iz4.j(jisVar, jisVar2, jisVar5, jisVar6, new jis(string9, strC2, R.drawable.ic_denali_recenter));
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        xot xotVar = (xot) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            vlf vlfVar = vlf.u;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            vlfVar.J(zti.G(xotVar, wceVar), ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 32.0f, 5), null, null, null, 2, 1, null, null, null, wceVar, 1769472, 924);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        m1i m1iVar = (m1i) this.c;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            e3o e3oVar = e3o.u;
            bpy bpyVar = new bpy(R.string.reviews_search_filter_unable_to_load_toast);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new lws((byte) 18);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.I;
            bpy bpyVar2 = new bpy(R.string.retry);
            boolean zJ = wceVar.j(m1iVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new mae(m1iVar, (byte) 1);
                wceVar.R0(objO1);
            }
            e3oVar.g(bpyVar, function0, null, null, bx8Var, null, bpyVar2, null, null, (Function0) objO1, null, false, wceVar, 48, 48, 1452);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        cso csoVar;
        boolean z3;
        Unit unit;
        ioy ioyVar;
        float f;
        float fFloatValue;
        Collection collection;
        byte b = this.b;
        float f2 = 0.0f;
        l7l l7lVar = l7l.b;
        boolean z4 = true;
        boolean z5 = false;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                iqg iqgVar = (iqg) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    zfx.b.getClass();
                    tb20.m(iqgVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.H, 7), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                hqg hqgVar = (hqg) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    zfx.b.getClass();
                    p510.v(hqgVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.I, 7), wceVar2, 8);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                jqg jqgVar = (jqg) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar3), bb20.k);
                    zfx.b.getClass();
                    sm30.j(jqgVar, ut3.J0(ut3.H0(o7lVarN, y29.G, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.I, 7), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                lqg lqgVar = (lqg) obj4;
                exh exhVar = (exh) obj;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                exhVar.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((wce) rk5Var4).h(exhVar) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    cb60.q(exhVar, lqgVar.a, wceVar4, iIntValue4 & 14);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                mwi mwiVar = (mwi) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    String str = mwiVar.p;
                    if (str == null) {
                        wceVar5.F0(551583185);
                        z = false;
                    } else {
                        z = false;
                        wceVar5.F0(551583186);
                        lwi.B(str, wceVar5, 0);
                    }
                    wceVar5.w(z);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                k2j k2jVar = (k2j) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    l3j.j(k2jVar, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                mek mekVar = (mek) obj4;
                x9k x9kVar = (x9k) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                x9kVar.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(x9kVar) ? 4 : 2;
                }
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    e9d e9dVar = mekVar.d.c;
                    if (e9dVar == null) {
                        wceVar7.F0(-1580520898);
                        wceVar7.w(false);
                        csoVar = null;
                    } else {
                        wceVar7.F0(87562787);
                        if (e9dVar instanceof FlexMapPadding$Dp) {
                            wceVar7.F0(-888868011);
                            wceVar7.w(false);
                            FlexMapPadding$Dp flexMapPadding$Dp = (FlexMapPadding$Dp) e9dVar;
                            csoVar = new cso(flexMapPadding$Dp.b, flexMapPadding$Dp.c, flexMapPadding$Dp.d, flexMapPadding$Dp.e);
                            z2 = false;
                        } else {
                            if (!(e9dVar instanceof d9d)) {
                                throw yjx.p(wceVar7, -888869411, false);
                            }
                            wceVar7.F0(-888866251);
                            cso csoVarD0 = f6j.d0((d9d) e9dVar, wceVar7);
                            z2 = false;
                            wceVar7.w(false);
                            csoVar = csoVarD0;
                        }
                        wceVar7.w(z2);
                    }
                    if (csoVar == null) {
                        csoVar = ut3.N(16.0f, 56.0f, 16.0f, 0.0f, 8);
                    }
                    x9kVar.a(null, csoVar, null, 0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0L, mekVar.d.a, 0L, false, 0.0f, wceVar7, 0, (iIntValue7 << 18) & 3670016, 63485);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                xme xmeVar = (xme) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((yvk) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    cwk.a.a(xmeVar, null, null, wceVar8, 3080);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                ccl cclVar = (ccl) obj4;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? ((wce) rk5Var9).h(obj) : ((wce) rk5Var9).j(obj) ? 4 : 2;
                }
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    wceVar9.Z(cclVar, wceVar9.p(), obj, false);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                oil oilVar = (oil) obj4;
                oil.j.set(oilVar, null);
                oilVar.c(null);
                return Unit.a;
            case 10:
                p1a p1aVar = (p1a) obj4;
                tfg tfgVar = (tfg) obj;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                tfgVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((wce) rk5Var10).h(tfgVar) ? 4 : 2;
                }
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    t2a t2aVar = (t2a) mri.F(tfgVar);
                    if (t2aVar == null) {
                        wceVar10.F0(1718702373);
                        wceVar10.w(false);
                    } else {
                        wceVar10.F0(1718702374);
                        waj.i(t2aVar, p1aVar.c(), wceVar10, 0, 0);
                        wceVar10.w(false);
                    }
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 11:
                hom homVar = (hom) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    mx8 mx8Var2 = mx8.a;
                    mcj.x(dx8.o, uq50.d0(wceVar11, R.string.navigator_stat_label_distance), homVar.d, 0.0f, wceVar11, 0, 8);
                    ax8 ax8Var = ax8.h;
                    mcj.x(ax8Var, uq50.d0(wceVar11, R.string.elevation_gain_label), homVar.e, 0.0f, wceVar11, 0, 8);
                    mcj.x(ax8Var, uq50.d0(wceVar11, R.string.elevation_loss_label), homVar.f, 90.0f, wceVar11, 3072, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 12:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar12 = (wce) ((rk5) obj2);
                wceVar12.F0(1376710443);
                o7l o7lVarN2 = yg8.n(o7lVar, ((crn) obj4).getColor().a(wceVar12, 0).a, pwt.b(y29.l));
                wceVar12.w(false);
                return o7lVarN2;
            case 13:
                ytn ytnVar = (ytn) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar13 = (wce) rk5Var12;
                if (wceVar13.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    j61.d(ytnVar.b, wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 14:
                cpn cpnVar = (cpn) obj4;
                iwh iwhVar = (iwh) obj;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                iwhVar.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= ((wce) rk5Var13).h(iwhVar) ? 4 : 2;
                }
                wce wceVar14 = (wce) rk5Var13;
                if (wceVar14.t0(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    if (cpnVar == null) {
                        wceVar14.F0(560911944);
                        z3 = false;
                        wceVar14.w(false);
                        unit = null;
                    } else {
                        z3 = false;
                        wceVar14.F0(560911945);
                        if (cpnVar instanceof bpn) {
                            wceVar14.F0(76901977);
                            uhj.f((bpn) cpnVar, wceVar14, 0);
                            wceVar14.w(false);
                        } else {
                            if (!(cpnVar instanceof apn)) {
                                throw yjx.p(wceVar14, 141025406, false);
                            }
                            wceVar14.F0(77124247);
                            uhj.e((apn) cpnVar, wceVar14, 0);
                            wceVar14.w(false);
                        }
                        wceVar14.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar14.F0(561366529);
                        zfx.b.getClass();
                        jwo.t(l7lVar, y29.D, wceVar14, z3);
                    } else {
                        wceVar14.F0(-674642850);
                        wceVar14.w(z3);
                    }
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 15:
                dol dolVar = (dol) obj4;
                Long l = (Long) obj;
                l.getClass();
                String str2 = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                str2.getClass();
                xwn xwnVar = new xwn(l, ResultEntryPoint.Logbook, str2, zBooleanValue, (String) null, 16);
                mxn mxnVar = mxn.c;
                dolVar.getClass();
                dolVar.b.y(xwnVar, mxnVar);
                return Unit.a;
            case 16:
                mvo mvoVar = (mvo) obj4;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar15 = (wce) rk5Var14;
                if (wceVar15.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    float f3 = y29.D;
                    o7l o7lVarG0 = ut3.G0(o7lVarE2, f3, y29.G);
                    ia3 ia3Var = jy9.p;
                    x05 x05VarA = v05.a(new j42(y29.H, true, new b31((byte) 25)), ia3Var, wceVar15, 48);
                    int iHashCode = Long.hashCode(wceVar15.T);
                    q2q q2qVarP = wceVar15.p();
                    o7l o7lVarF = e78.F(wceVar15, o7lVarG0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar);
                    } else {
                        wceVar15.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar15, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar15, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar15, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar15, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar15, o7lVarF, wa1Var4);
                    oo3.h(cn3.o0(2131232524, wceVar15, 0), null, null, null, null, 0.0f, null, wceVar15, 56, 124);
                    x05 x05VarA2 = v05.a(new j42(f3, true, new b31((byte) 25)), ia3Var, wceVar15, 48);
                    int iHashCode2 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP2 = wceVar15.p();
                    o7l o7lVarF2 = e78.F(wceVar15, l7lVar);
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar);
                    } else {
                        wceVar15.U0();
                    }
                    h7z.f(wceVar15, x05VarA2, wa1Var);
                    h7z.f(wceVar15, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar15, wa1Var3, wceVar15, qa0Var);
                    h7z.f(wceVar15, o7lVarF2, wa1Var4);
                    vlf vlfVar = vlf.u;
                    apy apyVar = new apy(mvoVar.a);
                    riy riyVar = riy.Size200;
                    mx8 mx8Var3 = zfx.a;
                    l29 l29Var = l29.d;
                    vlfVar.y(apyVar, phw.e(l7lVar, 1.0f), new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar15, 24624, 0, 992);
                    vlfVar.C(new apy(mvoVar.b), tiy.Size150, phw.e(l7lVar, 1.0f), null, new uhy(3), l29Var, 0, 0, null, wceVar15, 432, 0, 968);
                    wceVar15.w(true);
                    wceVar15.w(true);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 17:
                xho xhoVar = (xho) obj4;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue15 & 6) == 0) {
                    iIntValue15 |= ((wce) rk5Var15).h(ik3Var) ? 4 : 2;
                }
                wce wceVar16 = (wce) rk5Var15;
                if (wceVar16.t0(iIntValue15 & 1, (iIntValue15 & 19) != 18)) {
                    lny lnyVarZ = f9j.z(wceVar16);
                    ioy ioyVar2 = ((i39) wceVar16.n(b39.c)).o;
                    bx9 bx9Var = lm5.h;
                    float fX0 = ((j39) wceVar16.n(bx9Var)).x0(ik3Var.c());
                    j39 j39Var = (j39) wceVar16.n(bx9Var);
                    zfx.b.getClass();
                    float fX1 = j39Var.x0(y29.G);
                    float fX2 = ((j39) wceVar16.n(bx9Var)).x0(14.0f);
                    float fX3 = ((j39) wceVar16.n(bx9Var)).x0(y29.A);
                    List list = xhoVar.a;
                    int size = list.size();
                    while (size > 0) {
                        float f4 = fX0 - (((size - 1) * fX1) + ((fX2 + fX3) * size));
                        if (f4 > f2) {
                            wceVar16.F0(152239413);
                            List listF0 = CollectionsKt.F0(size, list);
                            boolean z6 = size < list.size() ? z4 : z5;
                            ioyVar = ioyVar2;
                            float f5 = (int) (lny.a(lnyVarZ, "...", ioyVar, 0, 0L, 1020).c >> 32);
                            int i = iz4.i(listF0);
                            List list2 = listF0;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((hc20) it.next()).a);
                            }
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            List listSplit$default = StringsKt__StringsKt.split$default(((hc20) CollectionsKt.d0(listF0)).a, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, null);
                            if (arrayList2.size() > 1) {
                                List listR = CollectionsKt.R(1, arrayList2);
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, listR));
                                Iterator it2 = listR.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(Float.valueOf((int) (lny.a(lnyVarZ, (String) it2.next(), ioyVar, 0, 0L, 1020).c >> 32)));
                                    it2 = it2;
                                    f5 = f5;
                                }
                                f = f5;
                                Iterator it3 = arrayList3.iterator();
                                fFloatValue = 0.0f;
                                while (it3.hasNext()) {
                                    fFloatValue += ((Number) it3.next()).floatValue();
                                }
                            } else {
                                f = f5;
                                fFloatValue = 0.0f;
                            }
                            float f6 = f4 - fFloatValue;
                            int size2 = listSplit$default.size();
                            while (true) {
                                if (size2 > 0) {
                                    String strConcat = (size2 != listSplit$default.size() || z6) ? CollectionsKt.b0(CollectionsKt.F0(size2, listSplit$default), ServerSentEventKt.SPACE, null, null, null, 62).concat(" ...") : CollectionsKt.b0(CollectionsKt.F0(size2, listSplit$default), ServerSentEventKt.SPACE, null, null, null, 62);
                                    int i2 = size2;
                                    if (((int) (lny.a(lnyVarZ, strConcat, ioyVar, 0, 0L, 1020).c >> 32)) <= f6) {
                                        arrayList2.set(i, strConcat);
                                        collection = arrayList2;
                                    } else {
                                        size2 = i2 - 1;
                                    }
                                } else if (f <= f6) {
                                    arrayList2.set(i, "...");
                                    collection = arrayList2;
                                } else {
                                    collection = y9a.b;
                                }
                            }
                            if (!collection.isEmpty()) {
                                wceVar16.F0(152760802);
                                zfx.b.getClass();
                                j42 j42Var = new j42(y29.G, true, new e42(jy9.p, (byte) 0));
                                ja3 ja3Var = jy9.m;
                                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                                idu iduVarA = hdu.a(j42Var, ja3Var, wceVar16, 48);
                                int iHashCode3 = Long.hashCode(wceVar16.T);
                                q2q q2qVarP3 = wceVar16.p();
                                o7l o7lVarF3 = e78.F(wceVar16, o7lVarD);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar16.J0();
                                if (wceVar16.S) {
                                    wceVar16.o(vuhVar2);
                                } else {
                                    wceVar16.U0();
                                }
                                h7z.f(wceVar16, iduVarA, ik5.g);
                                h7z.f(wceVar16, q2qVarP3, ik5.f);
                                h7z.b(wceVar16, Integer.valueOf(iHashCode3), ik5.j);
                                h7z.e(wceVar16, ik5.k);
                                h7z.f(wceVar16, o7lVarF3, ik5.d);
                                wceVar16.F0(-652813295);
                                int i3 = 0;
                                for (Object obj5 : collection) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    tho.i((hc20) listF0.get(i3), (String) obj5, null, wceVar16, 0);
                                    i3 = i4;
                                }
                                wceVar16.w(false);
                                wceVar16.w(true);
                                wceVar16.w(false);
                                wceVar16.w(false);
                                return Unit.a;
                            }
                            wceVar16.F0(153516148);
                            wceVar16.w(false);
                            wceVar16.w(false);
                        } else {
                            ioyVar = ioyVar2;
                            wceVar16.F0(153530036);
                            wceVar16.w(z5);
                        }
                        size--;
                        fX1 = fX1;
                        fX0 = fX0;
                        ioyVar2 = ioyVar;
                        fX3 = fX3;
                        f2 = 0.0f;
                        z4 = true;
                        z5 = false;
                    }
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 18:
                ((Integer) obj).getClass();
                ((e4p) obj4).F2((String) obj2, (String) obj3);
                return Unit.a;
            case 19:
                tnp tnpVar = (tnp) obj4;
                exh exhVar2 = (exh) obj;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                exhVar2.getClass();
                if ((iIntValue16 & 6) == 0) {
                    iIntValue16 |= ((wce) rk5Var16).h(exhVar2) ? 4 : 2;
                }
                wce wceVar17 = (wce) rk5Var16;
                if (wceVar17.t0(iIntValue16 & 1, (iIntValue16 & 19) != 18)) {
                    zfx.b.getClass();
                    float f7 = y29.E;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarA = exh.a(exhVar2, ut3.J0(l7lVar2, 0.0f, f7, 0.0f, 0.0f, 13), null, 7);
                    idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar17, 0);
                    int iHashCode4 = Long.hashCode(wceVar17.T);
                    q2q q2qVarP4 = wceVar17.p();
                    o7l o7lVarF4 = e78.F(wceVar17, o7lVarA);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar17.J0();
                    if (wceVar17.S) {
                        wceVar17.o(vuhVar3);
                    } else {
                        wceVar17.U0();
                    }
                    h7z.f(wceVar17, iduVarA2, ik5.g);
                    h7z.f(wceVar17, q2qVarP4, ik5.f);
                    h7z.b(wceVar17, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar17, ik5.k);
                    h7z.f(wceVar17, o7lVarF4, ik5.d);
                    vlf vlfVar2 = vlf.u;
                    apy apyVar2 = tnpVar.b;
                    o29 o29Var = o29.d;
                    vlfVar2.J(apyVar2, null, null, o29Var, viy.Size100, 0, 0, null, null, null, wceVar17, 24576, 998);
                    cpy cpyVar = tnpVar.c;
                    if (cpyVar == null) {
                        wceVar17.F0(-1193671414);
                        wceVar17.w(false);
                    } else {
                        wceVar17.F0(-1193671413);
                        vlfVar2.I(cpyVar, ut3.J0(l7lVar2, y29.C, 0.0f, 0.0f, 0.0f, 14), null, o29Var, uiy.Size100, 0, 0, null, null, null, wceVar17, 24576, 0, 996);
                        wceVar17.w(false);
                    }
                    wceVar17.w(true);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 20:
                qaq qaqVar = (qaq) obj;
                int iIntValue17 = ((Integer) obj3).intValue();
                qaqVar.getClass();
                ss4.r.D(qaqVar, (zdk) obj4, null, (rk5) obj2, (iIntValue17 & 14) | 3072);
                return Unit.a;
            case 21:
                v1o v1oVar = (v1o) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= ((wce) rk5Var17).h(jduVar) ? 4 : 2;
                }
                wce wceVar18 = (wce) rk5Var17;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    ghj.g(jduVar, v1oVar.a, wceVar18, iIntValue18 & 14);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 22:
                irr irrVar = (irr) obj4;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar19 = (wce) rk5Var18;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    baj.s(irrVar, null, wceVar19, 0, 2);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 23:
                pur purVar = (pur) obj4;
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                float f8 = -jdqVarS.c;
                fqw fqwVar = purVar.a;
                if (fqwVar.g() != f8) {
                    fqwVar.h(f8);
                    purVar.b.h(ixr.c(purVar.a(), f8, 0.0f));
                }
                int iB = gmk.b(purVar.a());
                int i5 = jdqVarS.c + iB;
                return ook.w0(ookVar, jdqVarS.b, i5 >= 0 ? i5 : 0, new ir(jdqVarS, iB, (byte) 7));
            case 24:
                wrr wrrVar = (wrr) obj4;
                exh exhVar3 = (exh) obj;
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                exhVar3.getClass();
                if ((iIntValue20 & 6) == 0) {
                    iIntValue20 |= ((wce) rk5Var19).h(exhVar3) ? 4 : 2;
                }
                wce wceVar20 = (wce) rk5Var19;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 19) != 18)) {
                    egc.p.u(new bpy(R.string.review_compose_rating_report_an_issue), exh.a(exhVar3, l7lVar, null, 7), null, null, wrrVar, 0, 0, wceVar20, 0, 108);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return a(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pnt pntVar = (pnt) obj4;
                rk5 rk5Var20 = (rk5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar21 = (wce) rk5Var20;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    vlf.u.I(pntVar.a, ut3.J0(l7l.b, 0.0f, 0.0f, 32.0f, 0.0f, 11), null, pntVar.b, null, 0, 0, null, null, null, wceVar21, 48, 0, 1012);
                } else {
                    wceVar21.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return b(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return c(obj, obj2, obj3);
            default:
                cpt cptVar = (cpt) obj4;
                o7l o7lVar2 = (o7l) obj;
                rk5 rk5Var21 = (rk5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                o7lVar2.getClass();
                if ((iIntValue22 & 6) == 0) {
                    iIntValue22 |= ((wce) rk5Var21).h(o7lVar2) ? 4 : 2;
                }
                wce wceVar22 = (wce) rk5Var21;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 19) != 18)) {
                    oo3.h(cn3.o0(R.drawable.ic_denali_star_filled, wceVar22, 0), null, phw.n(o7lVar2, cptVar.e), null, null, 0.0f, new ee3(cptVar.c.d(wceVar22), 5), wceVar22, 56, 56);
                } else {
                    wceVar22.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ pqg(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
