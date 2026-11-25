package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class npj {
    public static int b;
    public final MapView a;

    public npj(MapView mapView) {
        this.a = mapView;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0108  */
    public final void a(o7l o7lVar, aso asoVar, zy zyVar, long j, c4e c4eVar, d4e d4eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        aso asoVar2;
        int i4;
        int i5;
        long jC;
        int i6;
        int i7;
        o7l o7lVar2;
        aso csoVar;
        c4e c4eVar2;
        d4e d4eVar2;
        long j2;
        zy zyVar2;
        aso asoVar3;
        o7l o7lVar3;
        f6s f6sVarE;
        int i8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(611813904);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & SyslogConstants.LOG_ALERT) == 0) {
                asoVar2 = asoVar;
                i3 |= wceVar.h(asoVar2) ? 32 : 16;
            }
            i4 = i3 | 384;
            i5 = i2 & 8;
            if (i5 != 0) {
                i4 = i3 | 3456;
                jC = j;
            } else {
                jC = j;
                if ((i & 7168) == 0) {
                    if (wceVar.g(jC)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
            }
            i7 = 221184 | i4;
            if ((3670016 & i) == 0) {
                if (wceVar.h(this)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i7 |= i8;
            }
            if ((2995931 & i7) == 599186 || !wceVar.W()) {
                if (i9 != 0) {
                    o7lVar2 = l7l.b;
                } else {
                    o7lVar2 = o7lVar;
                }
                if (i10 != 0) {
                    csoVar = new cso(92.0f, 4.0f, 4.0f, 4.0f);
                } else {
                    csoVar = asoVar2;
                }
                ka3 ka3Var = jy9.i;
                if (i5 != 0) {
                    jC = uq50.c(4280192171L);
                }
                c4e c4eVarP = szr.p(1262236532, wceVar, new yoj(this, i7));
                d4e d4eVarP = szr.p(-195959649, wceVar, new zoj(this, i7, (byte) 0));
                gh5 gh5VarP = szr.p(20903796, wceVar, new zoj(this, i7, (byte) 1));
                int i11 = (i7 & 14) | 1572864 | (i7 & SyslogConstants.LOG_ALERT) | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | ((i7 << 3) & 29360128);
                long j3 = jC;
                b(o7lVar2, csoVar, j3, c4eVarP, d4eVarP, gh5VarP, wceVar, i11);
                c4eVar2 = c4eVarP;
                d4eVar2 = d4eVarP;
                j2 = j3;
                zyVar2 = ka3Var;
                asoVar3 = csoVar;
                o7lVar3 = o7lVar2;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar;
                zyVar2 = zyVar;
                c4eVar2 = c4eVar;
                asoVar3 = asoVar2;
                j2 = jC;
                d4eVar2 = d4eVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE == null) {
                return;
            }
            f6sVarE.d = new apj(this, o7lVar3, asoVar3, zyVar2, j2, c4eVar2, d4eVar2, i, i2);
        }
        i3 |= 48;
        asoVar2 = asoVar;
        i4 = i3 | 384;
        i5 = i2 & 8;
        if (i5 != 0) {
            i4 = i3 | 3456;
            jC = j;
        } else {
            jC = j;
            if ((i & 7168) == 0) {
                if (wceVar.g(jC)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
        }
        i7 = 221184 | i4;
        if ((3670016 & i) == 0) {
            if (wceVar.h(this)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i7 |= i8;
        }
        if ((2995931 & i7) == 599186) {
            if (i9 != 0) {
                o7lVar2 = l7l.b;
            } else {
                o7lVar2 = o7lVar;
            }
            if (i10 != 0) {
                csoVar = new cso(92.0f, 4.0f, 4.0f, 4.0f);
            } else {
                csoVar = asoVar2;
            }
            ka3 ka3Var2 = jy9.i;
            if (i5 != 0) {
                jC = uq50.c(4280192171L);
            }
            c4e c4eVarP2 = szr.p(1262236532, wceVar, new yoj(this, i7));
            d4e d4eVarP2 = szr.p(-195959649, wceVar, new zoj(this, i7, (byte) 0));
            gh5 gh5VarP2 = szr.p(20903796, wceVar, new zoj(this, i7, (byte) 1));
            int i12 = (i7 & 14) | 1572864 | (i7 & SyslogConstants.LOG_ALERT) | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | ((i7 << 3) & 29360128);
            long j4 = jC;
            b(o7lVar2, csoVar, j4, c4eVarP2, d4eVarP2, gh5VarP2, wceVar, i12);
            c4eVar2 = c4eVarP2;
            d4eVar2 = d4eVarP2;
            j2 = j4;
            zyVar2 = ka3Var2;
            asoVar3 = csoVar;
            o7lVar3 = o7lVar2;
        } else {
            if (i9 != 0) {
                o7lVar2 = l7l.b;
            } else {
                o7lVar2 = o7lVar;
            }
            if (i10 != 0) {
                csoVar = new cso(92.0f, 4.0f, 4.0f, 4.0f);
            } else {
                csoVar = asoVar2;
            }
            ka3 ka3Var3 = jy9.i;
            if (i5 != 0) {
                jC = uq50.c(4280192171L);
            }
            c4e c4eVarP3 = szr.p(1262236532, wceVar, new yoj(this, i7));
            d4e d4eVarP3 = szr.p(-195959649, wceVar, new zoj(this, i7, (byte) 0));
            gh5 gh5VarP3 = szr.p(20903796, wceVar, new zoj(this, i7, (byte) 1));
            int i13 = (i7 & 14) | 1572864 | (i7 & SyslogConstants.LOG_ALERT) | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | ((i7 << 3) & 29360128);
            long j5 = jC;
            b(o7lVar2, csoVar, j5, c4eVarP3, d4eVarP3, gh5VarP3, wceVar, i13);
            c4eVar2 = c4eVarP3;
            d4eVar2 = d4eVarP3;
            j2 = j5;
            zyVar2 = ka3Var3;
            asoVar3 = csoVar;
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new apj(this, o7lVar3, asoVar3, zyVar2, j2, c4eVar2, d4eVar2, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final void b(o7l o7lVar, aso asoVar, long j, c4e c4eVar, d4e d4eVar, gh5 gh5Var, rk5 rk5Var, int i) {
        Object objD;
        uhl uhlVar;
        Object obj;
        wce wceVar;
        int i2;
        byte b2;
        boolean z;
        npj npjVar;
        hpj hpjVar;
        wce wceVar2;
        byte b3;
        ?? r15;
        uhl uhlVar2;
        long j2;
        boolean z2;
        boolean z3;
        wce wceVar3;
        vlf vlfVar = vlf.t;
        ka3 ka3Var = jy9.i;
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(-1128289792);
        int i3 = (i & 14) == 0 ? (wceVar4.h(o7lVar) ? 4 : 2) | i : i;
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i3 |= wceVar4.h(asoVar) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= wceVar4.h(ka3Var) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= wceVar4.g(j) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i3 |= wceVar4.h(c4eVar) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= wceVar4.h(d4eVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((3670016 & i) == 0) {
            i3 |= wceVar4.h(gh5Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= wceVar4.h(this) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if ((i4 & 23967451) == 4793490 && wceVar4.W()) {
            wceVar4.w0();
            wceVar3 = wceVar4;
            j2 = j;
        } else {
            wceVar4.G0(-492369756);
            Object objO0 = wceVar4.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new hpj();
                wceVar4.R0(objO0);
            }
            wceVar4.w(false);
            hpj hpjVar2 = (hpj) objO0;
            Object objD2 = d6e.d(773894976, -492369756, wceVar4);
            if (objD2 == pk5Var) {
                Object mm5Var = new mm5(isg.y(h.b, wceVar4));
                wceVar4.R0(mm5Var);
                objD2 = mm5Var;
            }
            wceVar4.w(false);
            to6 to6Var = ((mm5) objD2).b;
            wceVar4.w(false);
            wceVar4.G0(-492369756);
            Object objO1 = wceVar4.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                wceVar4.R0(objO1);
            }
            wceVar4.w(false);
            uhl uhlVar3 = (uhl) objO1;
            wceVar4.G0(-492369756);
            Object objO2 = wceVar4.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                wceVar4.R0(objO2);
            }
            wceVar4.w(false);
            uhl uhlVar4 = (uhl) objO2;
            wceVar4.G0(-492369756);
            Object objO3 = wceVar4.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlfVar);
                wceVar4.R0(objO3);
            }
            wceVar4.w(false);
            uhl uhlVar5 = (uhl) objO3;
            wceVar4.G0(-492369756);
            Object objO4 = wceVar4.o0();
            if (objO4 == pk5Var) {
                objO4 = b.d(null, vlfVar);
                wceVar4.R0(objO4);
            }
            wceVar4.w(false);
            uhl uhlVar6 = (uhl) objO4;
            wceVar4.G0(-492369756);
            Object objO5 = wceVar4.o0();
            if (objO5 == pk5Var) {
                objD = b.d(null, vlfVar);
                wceVar4.R0(objD);
            } else {
                objD = objO5;
            }
            wceVar4.w(false);
            uhl uhlVar7 = (uhl) objD;
            wceVar4.G0(-492369756);
            Object objO6 = wceVar4.o0();
            if (objO6 == pk5Var) {
                objO6 = b.d(null, vlfVar);
                wceVar4.R0(objO6);
            }
            wceVar4.w(false);
            uhl uhlVar8 = (uhl) objO6;
            Boolean bool = (Boolean) uhlVar6.getValue();
            Boolean bool2 = (Boolean) uhlVar7.getValue();
            Object[] objArr = {hpjVar2, uhlVar6, uhlVar7, uhlVar8};
            wceVar4.G0(-568225417);
            boolean zH = false;
            for (int i5 = 0; i5 < 4; i5++) {
                zH |= wceVar4.h(objArr[i5]);
            }
            Object objO7 = wceVar4.o0();
            if (zH || objO7 == pk5Var) {
                uhlVar = uhlVar8;
                obj = uhlVar7;
                objO7 = new zx5(hpjVar2, uhlVar6, obj, uhlVar, null, (byte) 11);
                wceVar4.R0(objO7);
            } else {
                uhlVar = uhlVar8;
                obj = uhlVar7;
            }
            wceVar4.w(false);
            isg.m(bool, bool2, (Function2) objO7, wceVar4);
            wceVar4.G0(707318782);
            if (((Boolean) uhlVar4.getValue()).booleanValue()) {
                wceVar4.G0(1157296644);
                boolean zH2 = wceVar4.h(uhlVar4);
                Object objO8 = wceVar4.o0();
                if (zH2 || objO8 == pk5Var) {
                    objO8 = new woj(uhlVar4, (byte) 3);
                    wceVar4.R0(objO8);
                }
                wceVar4.w(false);
                wceVar4.G0(511388516);
                boolean zH3 = wceVar4.h(this) | wceVar4.h(uhlVar4);
                Object objO9 = wceVar4.o0();
                if (zH3 || objO9 == pk5Var) {
                    objO9 = new ge(this, uhlVar4, (byte) 17);
                    wceVar4.R0(objO9);
                }
                wceVar4.w(false);
                wceVar4.G0(511388516);
                boolean zH4 = wceVar4.h(uhlVar6) | wceVar4.h(uhlVar4);
                Object objO10 = wceVar4.o0();
                if (zH4 || objO10 == pk5Var) {
                    z3 = false;
                    objO10 = new voj(uhlVar6, uhlVar4, (byte) 0);
                    wceVar4.R0(objO10);
                } else {
                    z3 = false;
                }
                wceVar4.w(z3);
                wceVar4.G0(511388516);
                boolean zH5 = wceVar4.h(uhlVar6) | wceVar4.h(uhlVar4);
                Object objO11 = wceVar4.o0();
                if (zH5 || objO11 == pk5Var) {
                    b2 = 1;
                    objO11 = new voj(uhlVar6, uhlVar4, (byte) 1);
                    wceVar4.R0(objO11);
                } else {
                    b2 = 1;
                }
                wceVar4.w(false);
                Object obj2 = objO11;
                Object obj3 = objO10;
                Object obj4 = objO9;
                Object obj5 = objO8;
                z = false;
                i2 = 511388516;
                d4eVar.n(obj5, obj4, obj3, obj2, wceVar4, Integer.valueOf((i4 >> 3) & 57344));
                wceVar = wceVar4;
            } else {
                wceVar = wceVar4;
                i2 = 511388516;
                b2 = 1;
                z = false;
            }
            wceVar.w(z);
            wceVar.G0(707319360);
            if (((Boolean) uhlVar5.getValue()).booleanValue()) {
                wceVar.G0(1157296644);
                boolean zH6 = wceVar.h(uhlVar5);
                Object objO12 = wceVar.o0();
                if (zH6 || objO12 == pk5Var) {
                    z2 = false;
                    objO12 = new woj(uhlVar5, (byte) 0);
                    wceVar.R0(objO12);
                } else {
                    z2 = false;
                }
                wceVar.w(z2);
                wceVar.G0(i2);
                boolean zH7 = wceVar.h(obj) | wceVar.h(uhlVar5);
                Object objO13 = wceVar.o0();
                if (zH7 || objO13 == pk5Var) {
                    objO13 = new voj(obj, uhlVar5, (byte) 2);
                    wceVar.R0(objO13);
                }
                wceVar.w(false);
                wceVar.G0(i2);
                boolean zH8 = wceVar.h(obj) | wceVar.h(uhlVar5);
                Object objO14 = wceVar.o0();
                if (zH8 || objO14 == pk5Var) {
                    objO14 = new voj(obj, uhlVar5, (byte) 3);
                    wceVar.R0(objO14);
                }
                Object obj6 = objO14;
                wceVar.w(false);
                mpj mpjVar = (mpj) ((nqw) hpjVar2.c).getValue();
                wce wceVar5 = wceVar;
                gh5Var.n(objO12, objO13, obj6, Boolean.valueOf(mpjVar != null ? mpjVar.b : b2), wceVar5, Integer.valueOf((i4 >> 6) & 57344));
                wceVar = wceVar5;
            }
            wceVar.w(false);
            wceVar.G0(707319910);
            if (((Boolean) uhlVar3.getValue()).booleanValue()) {
                Object obj7 = (List) ((nqw) r25.b).getValue();
                wceVar.G0(1157296644);
                boolean zH9 = wceVar.h(uhlVar3);
                Object objO15 = wceVar.o0();
                if (zH9 || objO15 == pk5Var) {
                    objO15 = new woj(uhlVar3, b2);
                    wceVar.R0(objO15);
                }
                Object obj8 = objO15;
                wceVar.w(false);
                r15 = 0;
                b3 = 2;
                npjVar = this;
                wce wceVar6 = wceVar;
                hpjVar = r25;
                uhlVar2 = uhlVar3;
                c4eVar.invoke(obj7, obj8, new it3(to6Var, this, uhlVar3, uhlVar4, uhlVar5, r25), wceVar6, Integer.valueOf(((i4 >> 3) & 7168) | 8));
                wceVar2 = wceVar6;
            } else {
                npjVar = this;
                hpjVar = r25;
                wceVar2 = wceVar;
                b3 = 2;
                r15 = 0;
                uhlVar2 = uhlVar3;
            }
            wceVar2.w(r15);
            wceVar2.G0(707320999);
            o7l o7lVarA = fk3.a.a(ut3.E0(l7l.b, asoVar).d(o7lVar), ka3Var);
            wceVar2.G0(1157296644);
            boolean zH10 = wceVar2.h(uhlVar2);
            Object objO16 = wceVar2.o0();
            if (zH10 || objO16 == pk5Var) {
                objO16 = new woj(uhlVar2, b3);
                wceVar2.R0(objO16);
            }
            wceVar2.w(r15);
            o7l o7lVarP = e78.p(o7lVarA, new bq4((Function0) objO16, r15));
            wceVar2.w(r15);
            j2 = j;
            wce wceVar7 = wceVar2;
            oo3.h(cn3.o0(R.drawable.mapbox_attribution_default, wceVar2, r15), "Mapbox Attribution", o7lVarP, null, null, 0.0f, new ee3(j2, 5), wceVar7, 56, 56);
            wce wceVar8 = wceVar7;
            npjVar.c((mpj) uhlVar.getValue(), hpjVar, wceVar8, ((i4 >> 15) & 896) | 48);
            wceVar3 = wceVar8;
        }
        f6s f6sVarE = wceVar3.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new xoj(this, o7lVar, asoVar, j2, c4eVar, d4eVar, gh5Var, i);
    }

    public final void c(mpj mpjVar, hpj hpjVar, rk5 rk5Var, int i) {
        int i2;
        Object sncVar;
        Continuation continuation;
        hpjVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(14394738);
        if ((i & 14) == 0) {
            i2 = (wceVar.h(mpjVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i2 |= wceVar.h(hpjVar) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= wceVar.h(this) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && wceVar.W()) {
            wceVar.w0();
        } else {
            wceVar.G0(-492369756);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                StringBuilder sb = new StringBuilder("MAPBOX_ATTRIBUTION_COMPOSE_PLUGIN-");
                int i3 = b;
                b = i3 + 1;
                sb.append(i3);
                objO0 = sb.toString();
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            String str = (String) objO0;
            wceVar.G0(-492369756);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlf.t);
                wceVar.R0(objO1);
            }
            wceVar.w(false);
            uhl uhlVar = (uhl) objO1;
            Unit unit = Unit.a;
            wceVar.G0(1618982084);
            boolean zH = wceVar.h(this) | wceVar.h(str) | wceVar.h(uhlVar);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new cc1((Object) this, (Object) str, (Object) uhlVar, (byte) 8);
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            isg.f(unit, (Function1) objO2, wceVar);
            hpjVar.a(this.a, (yb2) uhlVar.getValue(), wceVar, ((i2 << 3) & 896) | 72);
            Boolean boolValueOf = mpjVar != null ? Boolean.valueOf(mpjVar.a) : null;
            yb2 yb2Var = (yb2) uhlVar.getValue();
            wceVar.G0(1618982084);
            boolean zH2 = wceVar.h(mpjVar) | wceVar.h(uhlVar) | wceVar.h(hpjVar);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                continuation = null;
                sncVar = new snc(mpjVar, uhlVar, hpjVar, continuation, (byte) 23);
                wceVar.R0(sncVar);
            } else {
                sncVar = objO3;
                continuation = null;
            }
            wceVar.w(false);
            isg.m(boolValueOf, yb2Var, (Function2) sncVar, wceVar);
            Object objValueOf = mpjVar != null ? Boolean.valueOf(mpjVar.b) : continuation;
            yb2 yb2Var2 = (yb2) uhlVar.getValue();
            wceVar.G0(1618982084);
            boolean zH3 = wceVar.h(mpjVar) | wceVar.h(uhlVar) | wceVar.h(hpjVar);
            Object objO4 = wceVar.o0();
            if (zH3 || objO4 == pk5Var) {
                n0j n0jVar = new n0j(mpjVar, uhlVar, hpjVar, continuation, (byte) 4);
                wceVar.R0(n0jVar);
                objO4 = n0jVar;
            }
            wceVar.w(false);
            isg.m(objValueOf, yb2Var2, (Function2) objO4, wceVar);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(this, mpjVar, hpjVar, i, (byte) 1);
    }

    public final void d(int i, rk5 rk5Var, List list, Function0 function0, Function1 function1) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-827143444);
        o7l o7lVarJ0 = ut3.J0(l7l.b, 10.0f, 0.0f, 10.0f, 0.0f, 10);
        vd9 vd9Var = new vd9(true, true, pav.Inherit, false, 192);
        gh5 gh5Var = ci5.a;
        nw4.a(function0, o7lVarJ0, ci5.b, szr.p(1964193568, wceVar, new lj9(list, this, i, function1)), null, 0L, 0L, vd9Var, wceVar, ((i >> 3) & 14) | 221616);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new mj9(this, list, function0, function1, i, (byte) 1);
    }

    public final void e(int i, rk5 rk5Var, Function0 function0, Function0 function1, Function0 function2, boolean z) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-309261801);
        if ((i & 14) == 0) {
            i2 = (wceVar2.h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i2 |= wceVar2.h(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= wceVar2.h(function2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= wceVar2.h(this) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && wceVar2.W()) {
            wceVar2.w0();
            wceVar = wceVar2;
        } else {
            int i3 = i2 << 3;
            wceVar = wceVar2;
            g(function0, null, function1, function2, null, z ? R.string.mapbox_attributionGeofencingConsentedNegative : R.string.mapbox_attributionGeofencingRevokedNegative, z ? R.string.mapbox_attributionGeofencingConsentedPositive : R.string.mapbox_attributionGeofencingRevokedPositive, R.string.mapbox_attributionGeofencingTitle, R.string.mapbox_attributionGeofencingMessage, wceVar, (i2 & 14) | (i3 & 896) | (i3 & 7168) | ((i2 << 15) & 1879048192), 18);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new ipj(this, function0, function1, function2, z, i);
    }

    public final void f(Function0 function0, Function0 function1, Function0 function2, Function0 function3, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1598250635);
        if ((i & 14) == 0) {
            i2 = (wceVar2.h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i2 |= wceVar2.h(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= wceVar2.h(function2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= wceVar2.h(function3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= wceVar2.h(this) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && wceVar2.W()) {
            wceVar2.w0();
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            g(function0, function1, function2, function3, Integer.valueOf(R.string.mapbox_attributionTelemetryNeutral), R.string.mapbox_attributionTelemetryNegative, R.string.mapbox_attributionTelemetryPositive, R.string.mapbox_attributionTelemetryTitle, R.string.mapbox_attributionTelemetryMessage, wceVar, (i2 & 8190) | ((i2 << 15) & 1879048192), 0);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new jz6(this, function0, function1, function2, function3, i, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0149  */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public final void g(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Integer num, int i, int i2, int i3, int i4, rk5 rk5Var, int i5, int i6) {
        int i7;
        Function0 function4;
        Function0 function5;
        Function0 function6;
        int i8;
        Integer num2;
        int i9;
        int i10;
        int i11;
        Function0 function7;
        Integer num3;
        wce wceVar;
        Integer num4;
        f6s f6sVarE;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2002858150);
        if ((i5 & 14) == 0) {
            i7 = (wceVar2.h(function0) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i18 = i6 & 2;
        if (i18 == 0) {
            if ((i5 & SyslogConstants.LOG_ALERT) == 0) {
                function4 = function1;
                i7 |= wceVar2.h(function4) ? 32 : 16;
            }
            if ((i5 & 896) == 0) {
                function5 = function2;
                if (wceVar2.h(function5)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i7 |= i17;
            } else {
                function5 = function2;
            }
            if ((i5 & 7168) == 0) {
                function6 = function3;
                if (wceVar2.h(function6)) {
                    i16 = 2048;
                } else {
                    i16 = 1024;
                }
                i7 |= i16;
            } else {
                function6 = function3;
            }
            i8 = i6 & 16;
            if (i8 != 0) {
                if ((57344 & i5) == 0) {
                    num2 = num;
                    if (wceVar2.h(num2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i7 |= i9;
                }
                if ((458752 & i5) == 0) {
                    i10 = i;
                    if (wceVar2.f(i10)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i15;
                } else {
                    i10 = i;
                }
                if ((3670016 & i5) != 0) {
                    if (wceVar2.f(i2)) {
                        i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i14 = 524288;
                    }
                    i7 |= i14;
                }
                if ((29360128 & i5) == 0) {
                    if (wceVar2.f(i3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
                if ((234881024 & i5) == 0) {
                    if (wceVar2.f(i4)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i7 |= i12;
                }
                i11 = i7;
                if ((i11 & 191739611) == 38347922 || !wceVar2.W()) {
                    if (i18 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    gh5 gh5Var = ci5.a;
                    function4 = function7;
                    num2 = num3;
                    wceVar = wceVar2;
                    nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
                } else {
                    wceVar2.w0();
                    wceVar = wceVar2;
                }
                num4 = num2;
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                f6sVarE.d = new lpj(this, function0, function4, function2, function3, num4, i, i2, i3, i4, i5, i6);
            }
            i7 |= 24576;
            num2 = num;
            if ((458752 & i5) == 0) {
                i10 = i;
                if (wceVar2.f(i10)) {
                    i15 = 131072;
                } else {
                    i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i15;
            } else {
                i10 = i;
            }
            if ((3670016 & i5) != 0) {
                if (wceVar2.f(i2)) {
                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i14 = 524288;
                }
                i7 |= i14;
            }
            if ((29360128 & i5) == 0) {
                if (wceVar2.f(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
            if ((234881024 & i5) == 0) {
                if (wceVar2.f(i4)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i7 |= i12;
            }
            i11 = i7;
            if ((i11 & 191739611) == 38347922) {
                if (i18 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                gh5 gh5Var2 = ci5.a;
                function4 = function7;
                num2 = num3;
                wceVar = wceVar2;
                nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
            } else {
                if (i18 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                gh5 gh5Var3 = ci5.a;
                function4 = function7;
                num2 = num3;
                wceVar = wceVar2;
                nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
            }
            num4 = num2;
            f6sVarE = wceVar.E();
            if (f6sVarE == null) {
                return;
            }
            f6sVarE.d = new lpj(this, function0, function4, function2, function3, num4, i, i2, i3, i4, i5, i6);
        }
        i7 |= 48;
        function4 = function1;
        if ((i5 & 896) == 0) {
            function5 = function2;
            if (wceVar2.h(function5)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i7 |= i17;
        } else {
            function5 = function2;
        }
        if ((i5 & 7168) == 0) {
            function6 = function3;
            if (wceVar2.h(function6)) {
                i16 = 2048;
            } else {
                i16 = 1024;
            }
            i7 |= i16;
        } else {
            function6 = function3;
        }
        i8 = i6 & 16;
        if (i8 != 0) {
            if ((57344 & i5) == 0) {
                num2 = num;
                if (wceVar2.h(num2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i7 |= i9;
            }
            if ((458752 & i5) == 0) {
                i10 = i;
                if (wceVar2.f(i10)) {
                    i15 = 131072;
                } else {
                    i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i15;
            } else {
                i10 = i;
            }
            if ((3670016 & i5) != 0) {
                if (wceVar2.f(i2)) {
                    i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i14 = 524288;
                }
                i7 |= i14;
            }
            if ((29360128 & i5) == 0) {
                if (wceVar2.f(i3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
            if ((234881024 & i5) == 0) {
                if (wceVar2.f(i4)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i7 |= i12;
            }
            i11 = i7;
            if ((i11 & 191739611) == 38347922) {
                if (i18 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                gh5 gh5Var4 = ci5.a;
                function4 = function7;
                num2 = num3;
                wceVar = wceVar2;
                nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
            } else {
                if (i18 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                gh5 gh5Var5 = ci5.a;
                function4 = function7;
                num2 = num3;
                wceVar = wceVar2;
                nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
            }
            num4 = num2;
            f6sVarE = wceVar.E();
            if (f6sVarE == null) {
                return;
            }
            f6sVarE.d = new lpj(this, function0, function4, function2, function3, num4, i, i2, i3, i4, i5, i6);
        }
        i7 |= 24576;
        num2 = num;
        if ((458752 & i5) == 0) {
            i10 = i;
            if (wceVar2.f(i10)) {
                i15 = 131072;
            } else {
                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 |= i15;
        } else {
            i10 = i;
        }
        if ((3670016 & i5) != 0) {
            if (wceVar2.f(i2)) {
                i14 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i14 = 524288;
            }
            i7 |= i14;
        }
        if ((29360128 & i5) == 0) {
            if (wceVar2.f(i3)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i7 |= i13;
        }
        if ((234881024 & i5) == 0) {
            if (wceVar2.f(i4)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i7 |= i12;
        }
        i11 = i7;
        if ((i11 & 191739611) == 38347922) {
            if (i18 != 0) {
                function7 = null;
            } else {
                function7 = function4;
            }
            if (i8 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            gh5 gh5Var6 = ci5.a;
            function4 = function7;
            num2 = num3;
            wceVar = wceVar2;
            nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
        } else {
            if (i18 != 0) {
                function7 = null;
            } else {
                function7 = function4;
            }
            if (i8 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            gh5 gh5Var7 = ci5.a;
            function4 = function7;
            num2 = num3;
            wceVar = wceVar2;
            nw4.b(function0, szr.p(1529533678, wceVar2, new jpj(function7, num3, i11, function5, i10, function6, i2)), null, szr.p(-328874384, wceVar2, new kpj(i3, i11, (byte) 0)), szr.p(889405233, wceVar2, new kpj(i4, i11, (byte) 1)), null, 0L, 0L, null, wceVar, (i11 & 14) | 27696, 484);
        }
        num4 = num2;
        f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lpj(this, function0, function4, function2, function3, num4, i, i2, i3, i4, i5, i6);
    }

    public final void h(String str) {
        MapView mapView = this.a;
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            mapView.getContext().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(mapView.getContext(), R.string.mapbox_attributionErrorNoBrowser, 1).show();
        } catch (Throwable th) {
            Toast.makeText(mapView.getContext(), th.getLocalizedMessage(), 1).show();
        }
    }
}
