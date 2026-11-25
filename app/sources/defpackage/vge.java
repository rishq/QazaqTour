package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import androidx.camera.core.impl.utils.InterruptedRuntimeException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import com.alltrails.infra.db.database.user.UserDatabase;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vge implements jcg, t5e {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public vge(String str, byte b) {
        this.b = b;
        switch (b) {
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                str.getClass();
                this.c = str;
                this.d = new HashMap();
                this.e = new HashMap();
                break;
            default:
                ijc ijcVar = new ijc();
                this.d = ijcVar;
                this.e = ijcVar;
                this.c = str;
                break;
        }
    }

    public static zqg L(ld4 ld4Var) {
        ld4Var.getClass();
        int i = xog.b[ld4Var.i.a.ordinal()];
        if (i == 1 || i == 2) {
            return new vqg(ld4Var.a);
        }
        if (i == 3) {
            return yqg.a;
        }
        if (i == 4) {
            return wqg.a;
        }
        k530.a();
        return null;
    }

    public static irg M(ld4 ld4Var) {
        if (ld4Var == null) {
            return hrg.a;
        }
        long j = ld4Var.a;
        String str = ld4Var.b;
        String str2 = ld4Var.c;
        kd4 kd4Var = ld4Var.i;
        jd4 jd4Var = kd4Var.a;
        return new grg(j, str, str2, jd4Var == jd4.Joined, jd4Var == jd4.Completed, jd4Var == jd4.NotJoined || jd4Var == jd4.Left, kd4Var.c, kd4Var.g, jd4Var, ld4Var.e);
    }

    public static srg N(ld4 ld4Var) {
        if (ld4Var != null) {
            int i = xog.b[ld4Var.i.a.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3 && i != 4) {
                    k530.a();
                    return null;
                }
                int i2 = xog.c[ld4Var.f.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    return new qrg(new bpy(R.string.challenges_status_badge_joined));
                }
                if (i2 == 3) {
                    return new qrg(new bpy(R.string.challenges_status_badge_past_challenge));
                }
                k530.a();
                return null;
            }
        }
        return rrg.a;
    }

    public boolean A() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (((String) this.e) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.e = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.c).readLine();
                this.e = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.e = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:102:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:105:0x0300  */
    /* JADX WARN: Code duplicated, block: B:107:0x0310  */
    /* JADX WARN: Code duplicated, block: B:109:0x0320  */
    /* JADX WARN: Code duplicated, block: B:119:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[LOOP:1: B:41:0x0115->B:121:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7 A[LOOP:0: B:34:0x00f1->B:36:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0111  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128 A[EDGE_INSN: B:46:0x0128->B:47:0x012a BREAK  A[LOOP:1: B:41:0x0115->B:121:?]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:52:0x015b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0163  */
    /* JADX WARN: Code duplicated, block: B:55:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:58:0x017f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:64:0x019c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0204  */
    /* JADX WARN: Code duplicated, block: B:76:0x020e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0218  */
    /* JADX WARN: Code duplicated, block: B:79:0x0224  */
    /* JADX WARN: Code duplicated, block: B:81:0x022e  */
    /* JADX WARN: Code duplicated, block: B:82:0x023a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0244  */
    /* JADX WARN: Code duplicated, block: B:85:0x0250  */
    /* JADX WARN: Code duplicated, block: B:87:0x025a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x0281  */
    /* JADX WARN: Code duplicated, block: B:91:0x028b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0295  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c1  */
    public Object B(yk6 yk6Var, pau pauVar, List list, List list2) {
        ave aveVar;
        List list3;
        List list4;
        uue uueVar;
        List list5;
        tr7 tr7Var;
        vie vieVarC;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        ur7 ur7Var;
        uos uosVar;
        ceh cehVarB;
        z0u z0uVar;
        ArrayList arrayList3;
        List listA0;
        cuq cuqVar;
        b1u b1uVar;
        ceh cehVarB2;
        w0u w0uVar;
        b1u b1uVar2;
        ceh cehVarB3;
        w0u w0uVar2;
        Iterator it2;
        if (yk6Var instanceof ave) {
            aveVar = (ave) yk6Var;
            int i = aveVar.m;
            if ((i & Level.ALL_INT) != 0) {
                aveVar.m = i - Level.ALL_INT;
            } else {
                aveVar = new ave(this, yk6Var);
            }
        } else {
            aveVar = new ave(this, yk6Var);
        }
        ave aveVar2 = aveVar;
        Object objE = aveVar2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aveVar2.m;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objE);
            wu7 wu7Var = (wu7) this.c;
            List listJ = iz4.j(((b1u) CollectionsKt.d0(list)).c(), ((b1u) CollectionsKt.U(list)).c());
            kbu kbuVar = (kbu) ((pbu) this.e).C2().getValue();
            aveVar2.h = list;
            aveVar2.i = list2;
            aveVar2.m = 1;
            objE = ((jv7) wu7Var).e(listJ, pauVar, kbuVar, aveVar2);
            if (objE != vo6Var) {
                list3 = list;
                list4 = list2;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            list4 = aveVar2.i;
            List list6 = aveVar2.h;
            hzg.W(objE);
            list3 = list6;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uueVar = aveVar2.j;
            List list7 = aveVar2.i;
            list5 = aveVar2.h;
            hzg.W(objE);
        }
        if (((Boolean) objE).booleanValue()) {
            return n7u.c;
        }
        tr7Var = vr7.a;
        vieVarC = ((b1u) CollectionsKt.U(list5)).c();
        tue tueVar = (tue) uueVar;
        Object obj = tueVar.a;
        Object obj2 = tueVar.a;
        ArrayList arrayList4 = ((tyt) obj).a;
        arrayList = new ArrayList();
        it = arrayList4.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, x2j.j0((cci) it.next()));
        }
        arrayList2 = ((tyt) obj2).a;
        if (arrayList2.isEmpty()) {
            it2 = arrayList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    ur7Var = ur7.SmartTap;
                    break;
                }
                if (((cci) it2.next()).b) {
                    ur7Var = ur7.FreeDraw;
                    break;
                }
            }
        } else {
            ur7Var = ur7.SmartTap;
            break;
        }
        vieVarC.getClass();
        uosVar = tos.a;
        cehVarB = uosVar.b(z0u.class);
        if (cehVarB.equals(uosVar.b(w0u.class))) {
            z0uVar = (z0u) new w0u(vieVarC);
        } else if (cehVarB.equals(uosVar.b(x0u.class))) {
            z0uVar = (z0u) new x0u(vieVarC);
        } else if (cehVarB.equals(uosVar.b(a1u.class))) {
            z0uVar = (z0u) new a1u(vieVarC);
        } else if (cehVarB.equals(uosVar.b(y0u.class))) {
            z0uVar = (z0u) new y0u(vieVarC);
        } else {
            if (cehVarB.equals(uosVar.b(z0u.class))) {
                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(z0u.class).A()));
                return null;
            }
            z0uVar = new z0u(vieVarC);
        }
        if (arrayList.isEmpty()) {
            tr7Var.getClass();
            cuqVar = tr7.b;
        } else {
            if (ur7Var == ur7.FreeDraw) {
                arrayList3 = arrayList;
            } else {
                arrayList3 = null;
            }
            if (arrayList3 != null) {
                listA0 = x2j.a0(arrayList3);
            } else {
                listA0 = arrayList;
            }
            double[][] dArrM0 = x2j.m0(listA0);
            List listJ2 = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
            Double dValueOf = Double.valueOf(100000.0d);
            cuqVar = new cuq(dArrM0, new guq(listJ2, iz4.j(dValueOf, dValueOf)));
        }
        sr7 sr7Var = new sr7(z0uVar, cuqVar, arrayList, ur7Var);
        vei veiVarB = a.b();
        b1uVar = (b1u) CollectionsKt.U(list5);
        cehVarB2 = uosVar.b(w0u.class);
        if (cehVarB2.equals(uosVar.b(w0u.class))) {
            w0uVar = new w0u(b1uVar.c());
        } else if (cehVarB2.equals(uosVar.b(x0u.class))) {
            w0uVar = (w0u) new x0u(b1uVar.c());
        } else if (cehVarB2.equals(uosVar.b(a1u.class))) {
            w0uVar = (w0u) new a1u(b1uVar.c());
        } else if (cehVarB2.equals(uosVar.b(y0u.class))) {
            w0uVar = (w0u) new y0u(b1uVar.c());
        } else {
            if (cehVarB2.equals(uosVar.b(z0u.class))) {
                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                return r8;
            }
            w0uVar = (w0u) new z0u(b1uVar.c());
        }
        veiVarB.add(new f7u(w0uVar));
        b1uVar2 = (b1u) CollectionsKt.d0(list5);
        cehVarB3 = uosVar.b(w0u.class);
        if (cehVarB3.equals(uosVar.b(w0u.class))) {
            w0uVar2 = new w0u(b1uVar2.c());
        } else if (cehVarB3.equals(uosVar.b(x0u.class))) {
            w0uVar2 = (w0u) new x0u(b1uVar2.c());
        } else if (cehVarB3.equals(uosVar.b(a1u.class))) {
            w0uVar2 = (w0u) new a1u(b1uVar2.c());
        } else if (cehVarB3.equals(uosVar.b(y0u.class))) {
            w0uVar2 = (w0u) new y0u(b1uVar2.c());
        } else {
            if (cehVarB3.equals(uosVar.b(z0u.class))) {
                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                return 0;
            }
            w0uVar2 = (w0u) new z0u(b1uVar2.c());
        }
        veiVarB.add(new g7u(w0uVar2));
        veiVarB.add(new z6u(sr7Var));
        return new n7u(a.a(veiVarB), ((tyt) obj2).c);
        uue uueVar2 = (uue) objE;
        if (uueVar2 != null) {
            if (uueVar2 instanceof tue) {
                io6 io6Var = (io6) this.d;
                snc sncVar = new snc(this, list4, uueVar2, continuation, (byte) 8);
                aveVar2.h = list3;
                aveVar2.i = null;
                aveVar2.j = uueVar2;
                aveVar2.m = 2;
                objE = ln1.K0(io6Var, sncVar, aveVar2);
                if (objE != vo6Var) {
                    uueVar = uueVar2;
                    list5 = list3;
                    if (((Boolean) objE).booleanValue()) {
                        return n7u.c;
                    }
                    tr7Var = vr7.a;
                    vieVarC = ((b1u) CollectionsKt.U(list5)).c();
                    tue tueVar2 = (tue) uueVar;
                    Object obj3 = tueVar2.a;
                    Object obj4 = tueVar2.a;
                    ArrayList arrayList5 = ((tyt) obj3).a;
                    arrayList = new ArrayList();
                    it = arrayList5.iterator();
                    while (it.hasNext()) {
                        oz4.w(arrayList, x2j.j0((cci) it.next()));
                    }
                    arrayList2 = ((tyt) obj4).a;
                    if (arrayList2.isEmpty()) {
                        it2 = arrayList2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                ur7Var = ur7.SmartTap;
                                break;
                            }
                            if (((cci) it2.next()).b) {
                                ur7Var = ur7.FreeDraw;
                                break;
                            }
                        }
                    } else {
                        ur7Var = ur7.SmartTap;
                        break;
                    }
                    vieVarC.getClass();
                    uosVar = tos.a;
                    cehVarB = uosVar.b(z0u.class);
                    if (cehVarB.equals(uosVar.b(w0u.class))) {
                        z0uVar = (z0u) new w0u(vieVarC);
                    } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                        z0uVar = (z0u) new x0u(vieVarC);
                    } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                        z0uVar = (z0u) new a1u(vieVarC);
                    } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                        z0uVar = (z0u) new y0u(vieVarC);
                    } else {
                        if (cehVarB.equals(uosVar.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(z0u.class).A()));
                            return null;
                        }
                        z0uVar = new z0u(vieVarC);
                    }
                    if (arrayList.isEmpty()) {
                        tr7Var.getClass();
                        cuqVar = tr7.b;
                    } else {
                        if (ur7Var == ur7.FreeDraw) {
                            arrayList3 = arrayList;
                        } else {
                            arrayList3 = null;
                        }
                        if (arrayList3 != null) {
                            listA0 = x2j.a0(arrayList3);
                        } else {
                            listA0 = arrayList;
                        }
                        double[][] dArrM1 = x2j.m0(listA0);
                        List listJ3 = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                        Double dValueOf2 = Double.valueOf(100000.0d);
                        cuqVar = new cuq(dArrM1, new guq(listJ3, iz4.j(dValueOf2, dValueOf2)));
                    }
                    sr7 sr7Var2 = new sr7(z0uVar, cuqVar, arrayList, ur7Var);
                    vei veiVarB2 = a.b();
                    b1uVar = (b1u) CollectionsKt.U(list5);
                    cehVarB2 = uosVar.b(w0u.class);
                    if (cehVarB2.equals(uosVar.b(w0u.class))) {
                        w0uVar = new w0u(b1uVar.c());
                    } else if (cehVarB2.equals(uosVar.b(x0u.class))) {
                        w0uVar = (w0u) new x0u(b1uVar.c());
                    } else if (cehVarB2.equals(uosVar.b(a1u.class))) {
                        w0uVar = (w0u) new a1u(b1uVar.c());
                    } else if (cehVarB2.equals(uosVar.b(y0u.class))) {
                        w0uVar = (w0u) new y0u(b1uVar.c());
                    } else {
                        if (cehVarB2.equals(uosVar.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                            return r8;
                        }
                        w0uVar = (w0u) new z0u(b1uVar.c());
                    }
                    veiVarB2.add(new f7u(w0uVar));
                    b1uVar2 = (b1u) CollectionsKt.d0(list5);
                    cehVarB3 = uosVar.b(w0u.class);
                    if (cehVarB3.equals(uosVar.b(w0u.class))) {
                        w0uVar2 = new w0u(b1uVar2.c());
                    } else if (cehVarB3.equals(uosVar.b(x0u.class))) {
                        w0uVar2 = (w0u) new x0u(b1uVar2.c());
                    } else if (cehVarB3.equals(uosVar.b(a1u.class))) {
                        w0uVar2 = (w0u) new a1u(b1uVar2.c());
                    } else if (cehVarB3.equals(uosVar.b(y0u.class))) {
                        w0uVar2 = (w0u) new y0u(b1uVar2.c());
                    } else {
                        if (cehVarB3.equals(uosVar.b(z0u.class))) {
                            k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                            return 0;
                        }
                        w0uVar2 = (w0u) new z0u(b1uVar2.c());
                    }
                    veiVarB2.add(new g7u(w0uVar2));
                    veiVarB2.add(new z6u(sr7Var2));
                    return new n7u(a.a(veiVarB2), ((tyt) obj4).c);
                }
                return vo6Var;
            }
            if (uueVar2 instanceof sue) {
                return n7u.c;
            }
        }
        k530.a();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(long j, yk6 yk6Var) {
        eze ezeVar;
        vge vgeVar;
        Object objA;
        if (yk6Var instanceof eze) {
            ezeVar = (eze) yk6Var;
            int i = ezeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ezeVar.j = i - Level.ALL_INT;
            } else {
                ezeVar = new eze(this, yk6Var);
            }
        } else {
            ezeVar = new eze(this, yk6Var);
        }
        Object obj = ezeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ezeVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            Continuation continuation = null;
            vgeVar = this;
            ii1 ii1Var = new ii1(vgeVar, j, continuation, HttpConstants.CR);
            nm9 nm9Var = new nm9(2, continuation, (byte) 8);
            ezeVar.j = 1;
            objA = yzaVar.a(ii1Var, nm9Var, ezeVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
            vgeVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new cze((v3w) objA);
        }
        tfj.h(((ofy) vgeVar.e).a(), "GetShareLinkUseCase", "Problem fetching shareable link", thB, null, null, 24);
        return thB instanceof NetworkDisconnectedException ? bze.a : aze.a;
    }

    public void D() {
        ((a92) this.c).set(0);
        ((xs4) this.d).h(new i1m((byte) 25));
    }

    public String E() {
        if (!A()) {
            ea20.f();
            return null;
        }
        String str = (String) this.e;
        this.e = null;
        return str;
    }

    public f74 F(ca6 ca6Var) {
        xs4 xs4Var = (xs4) this.d;
        t1n t1nVar = new t1n();
        t1nVar.a = ca6Var;
        return xs4Var.b(t1nVar, (nam) this.e);
    }

    public void G(e1j e1jVar) {
        this.c = e1jVar.a;
        this.e = e1jVar.c;
        this.d = e1jVar.b;
    }

    public void H(h1j h1jVar, c1j c1jVar) {
        h1jVar.getClass();
        int i = ngl.a[h1jVar.ordinal()];
        if (i == 1) {
            this.c = c1jVar;
            return;
        }
        if (i == 2) {
            this.e = c1jVar;
        } else if (i == 3) {
            this.d = c1jVar;
        } else {
            k530.a();
        }
    }

    public e1j I() {
        return new e1j((c1j) this.c, (c1j) this.d, (c1j) this.e);
    }

    public void J() {
        tfj.i((tfj) this.d, "LocationTrackingServiceDelegateImpl", "Starting new location provider", null, 12);
        qaj qajVarT = t();
        tfj.i(qajVarT.i.a(), "LocationProvider", "LocationProvider starting", null, 12);
        nbj nbjVar = qajVarT.s;
        pbj pbjVar = pbj.OFF;
        nbjVar.getClass();
        pbjVar.getClass();
        nbjVar.c = pbjVar;
        mj6 mj6VarB = qajVarT.b();
        qajVarT.t = mj6VarB;
        ln1.f0(mj6VarB, qajVarT.l, null, new h2f(qajVarT, null, (byte) 29), 2);
        ln1.D0((vf3) qajVarT.o.c, "LocationProvider", "Error updating filter statistics", null, new gzh(qajVarT, (byte) 21), 4);
        qajVarT.r = true;
    }

    public Unit K() {
        if (t().r) {
            qaj qajVarT = t();
            tfj.i(qajVarT.i.a(), "LocationProvider", "stop", null, 12);
            tfj.b(qajVarT.i.a(), "LocationProvider", "shutdownLocationVendors", null, 12);
            rbj rbjVar = qajVarT.p;
            if (rbjVar != null) {
                rbjVar.d();
            }
            qajVarT.p = null;
            qajVarT.g.e.cancel(1313);
            qajVarT.r = false;
            try {
                ect ectVar = gct.c;
                al6.Z(qajVarT.t, cn3.c("Location provider is stopping", null));
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object O(long j, long j2, ay0 ay0Var, Function2 function2, yk6 yk6Var) {
        lkk lkkVar;
        bkt bktVar = (bkt) this.d;
        if (yk6Var instanceof lkk) {
            lkkVar = (lkk) yk6Var;
            int i = lkkVar.k;
            if ((i & Level.ALL_INT) != 0) {
                lkkVar.k = i - Level.ALL_INT;
            } else {
                lkkVar = new lkk(this, yk6Var);
            }
        } else {
            lkkVar = new lkk(this, yk6Var);
        }
        Object objInvoke = lkkVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = lkkVar.k;
        if (i2 == 0) {
            hzg.W(objInvoke);
            ckt cktVar = (ckt) ((Map) bktVar.b.b.getValue()).get(new Long(j));
            if (cktVar != null && cktVar.b) {
                return Unit.a;
            }
            bktVar.a(j, true);
            ((hz0) this.e).b(new dkt(String.valueOf(j), String.valueOf(j2), ay0Var));
            Object l = new Long(j);
            lkkVar.h = j;
            lkkVar.k = 1;
            objInvoke = function2.invoke(l, lkkVar);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = lkkVar.h;
            hzg.W(objInvoke);
        }
        pyi pyiVar = (pyi) objInvoke;
        bz0 bz0Var = new bz0((Object) this, j, (byte) 12);
        pyiVar.getClass();
        if (pyiVar instanceof oyi) {
            bz0Var.invoke(((oyi) pyiVar).a);
        } else {
            if (!(pyiVar instanceof lyi)) {
                k530.a();
                return null;
            }
            ((lyi) pyiVar).a.getClass();
            bktVar.a(j, false);
            Unit unit = Unit.a;
        }
        return Unit.a;
    }

    public mdg a() {
        mdg mdgVar = new mdg((String) this.c, (byte) 1);
        mdgVar.d().putAll((HashMap) this.d);
        mdgVar.f().putAll((HashMap) this.e);
        return mdgVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v25, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    public isa b(wgw wgwVar) {
        ?? arrayList;
        hys hysVar = (hys) this.c;
        wsv wsvVar = (wsv) wgwVar.d;
        boolean z = wgwVar.c;
        String str = (String) wgwVar.e;
        hysVar.getClass();
        wsvVar.getClass();
        nsa nsaVarB = ((qsa) hysVar.d).b();
        lsa lsaVarE = ((ox50) hysVar.c).e();
        ov9 ov9Var = (ov9) hysVar.e;
        xxg xxgVar = (xxg) ov9Var.e;
        cr4 cr4Var = (cr4) ov9Var.h;
        euw euwVar = (euw) ov9Var.d;
        boolean z2 = wsvVar == wsv.PERIODIC_CACHE;
        boolean z3 = wsvVar != wsv.JVM_CRASH;
        if (!z2) {
            euwVar.y(cr4Var.d());
        }
        if (!wsvVar.getForceQuit() && ((obr) ov9Var.g).c.b() == lbr.BACKGROUND) {
            long jD = cr4Var.d();
            Collection<s7a> collectionValues = ((ConcurrentHashMap) euwVar.c).values();
            int i = 10;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, collectionValues));
            for (s7a s7aVar : collectionValues) {
                s7aVar.getClass();
                arrayList2.add(new gvw(s7aVar, new ArrayList()));
                collectionValues = collectionValues;
                i = 10;
            }
            Collection<s7a> collection = collectionValues;
            int iA = rjk.a(jz4.q(i, arrayList2));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : arrayList2) {
                linkedHashMap.put(((gvw) obj).a, obj);
            }
            ArrayList arrayList3 = new ArrayList();
            for (s7a s7aVar2 : collection) {
                gvw gvwVar = (gvw) linkedHashMap.get(s7aVar2);
                if (gvwVar != null) {
                    if (s7aVar2.getParent() != null) {
                        gvw gvwVar2 = (gvw) linkedHashMap.get(s7aVar2.getParent());
                        if (gvwVar2 != null) {
                            gvwVar2.b.add(gvwVar);
                        }
                    } else {
                        arrayList3.add(gvwVar);
                    }
                }
            }
            List listM0 = CollectionsKt.M0(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listM0) {
                if (((gvw) obj2).a.l() == nq2.ON_BACKGROUND) {
                    arrayList4.add(obj2);
                }
            }
            euw.z(jD, arrayList4);
        }
        List listS0 = null;
        if (z3) {
            try {
                ArrayList arrayListF = euwVar.f();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : arrayListF) {
                    s7a s7aVar3 = (s7a) obj3;
                    if (z2 || !s7aVar3.r(z4a.c)) {
                        arrayList5.add(obj3);
                    }
                }
                arrayList = new ArrayList();
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    xtw xtwVarSnapshot = ((s7a) it.next()).snapshot();
                    if (xtwVarSnapshot != null) {
                        arrayList.add(xtwVarSnapshot);
                    }
                }
            } catch (Throwable th) {
                ((zxg) xxgVar).c(kxg.d, th);
                arrayList = 0;
            }
        } else {
            arrayList = y9a.b;
        }
        ?? r10 = arrayList;
        ary aryVar = (ary) ov9Var.f;
        try {
            if (z2) {
                listS0 = CollectionsKt.s0(new ArrayList((ConcurrentLinkedQueue) euwVar.e), aryVar != null ? ((bry) aryVar).f() : y9a.b);
            } else {
                mp1 mp1Var = str != null ? mp1.b : null;
                if (aryVar != null) {
                    ((bry) aryVar).e();
                }
                listS0 = ((p27) ((n27) ov9Var.c)).c(z, mp1Var);
            }
        } catch (Throwable th2) {
            ((zxg) xxgVar).c(kxg.d, th2);
        }
        return new isa(nsaVarB, lsaVarE, "0.1.0", "spans", new vsv(listS0, r10, (Map) ov9Var.b));
    }

    public xsv c(pv9 pv9Var) {
        p27 p27Var = (p27) ((n27) this.d);
        if (p27Var.l == null) {
            synchronized (p27Var.j) {
                try {
                    if (p27Var.l == null) {
                        p27Var.l = p27Var.d(p27Var.a.E() / 1000000);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        o27 o27Var = p27Var.l;
        if (o27Var != null) {
            o27Var.a.c();
        }
        o27 o27Var2 = ((p27) ((n27) this.d)).l;
        return new xsv(o27Var2 != null ? o27Var2.b : "", ((zrv) this.e).b(), pv9Var.c, (lbr) pv9Var.g, pv9Var.b, (f7i) pv9Var.f, pv9Var.d, pv9Var.e);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public Object d(e020 e020Var, yk6 yk6Var) {
        jir jirVar;
        long j;
        long j2;
        sji sjiVar;
        sji sjiVar2;
        e020 e020Var2;
        long j3;
        long j4;
        ArrayList arrayList;
        e020 e020Var3 = e020Var;
        ijc ijcVar = (ijc) this.c;
        e6x e6xVar = (e6x) this.d;
        if (yk6Var instanceof jir) {
            jirVar = (jir) yk6Var;
            int i = jirVar.m;
            if ((i & Level.ALL_INT) != 0) {
                jirVar.m = i - Level.ALL_INT;
            } else {
                jirVar = new jir(this, yk6Var);
            }
        } else {
            jirVar = new jir(this, yk6Var);
        }
        Object objO = jirVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jirVar.m;
        if (i2 != 0) {
            if (i2 == 1) {
                j2 = jirVar.j;
                j = jirVar.i;
                e020Var3 = jirVar.h;
                hzg.W(objO);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j5 = jirVar.j;
                long j6 = jirVar.i;
                e020Var2 = jirVar.h;
                hzg.W(objO);
                j3 = j5;
                j4 = j6;
            }
            List list = e020Var2.e;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof b220) {
                    arrayList.add(obj);
                }
            }
            e6xVar.m(null, new efi(e020Var2.b, j3, j4, arrayList.size(), arrayList.size()));
            return Unit.a;
        }
        hzg.W(objO);
        l220 l220Var = (e020Var3 == null || (sjiVar2 = e020Var3.a) == null) ? null : sjiVar2.e;
        h0t h0tVar = (e020Var3 == null || (sjiVar = e020Var3.a) == null) ? null : sjiVar.c;
        if (e020Var3 != null && l220Var != null && h0tVar != null) {
            long j7 = h0tVar.a;
            long j8 = l220Var.a;
            List list2 = e020Var3.e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof b220) {
                    arrayList2.add(obj2);
                }
            }
            l220 l220Var2 = e020Var3.a.e;
            if ((l220Var2 == null || !l220.c(l220Var2.a)) && !arrayList2.isEmpty()) {
                if (!arrayList2.isEmpty()) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        if (!(((b220) it.next()).f instanceof lf5)) {
                        }
                    }
                    if (e6xVar.getValue() == null) {
                        jirVar.h = e020Var3;
                        jirVar.i = j7;
                        jirVar.j = j8;
                        jirVar.m = 1;
                        objO = ijcVar.o(j8, jirVar);
                        if (objO != vo6Var) {
                            j = j7;
                            j2 = j8;
                        }
                        return vo6Var;
                    }
                } else if (e6xVar.getValue() == null) {
                    jirVar.h = e020Var3;
                    jirVar.i = j7;
                    jirVar.j = j8;
                    jirVar.m = 1;
                    objO = ijcVar.o(j8, jirVar);
                    if (objO != vo6Var) {
                        j = j7;
                        j2 = j8;
                    }
                    return vo6Var;
                }
            }
        }
        return Unit.a;
        if (!((Boolean) objO).booleanValue()) {
            jirVar.h = e020Var3;
            jirVar.i = j;
            jirVar.j = j2;
            jirVar.m = 2;
            if (ijcVar.v(j2, jirVar) != vo6Var) {
                e020Var2 = e020Var3;
                j3 = j2;
                j4 = j;
                List list3 = e020Var2.e;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (obj instanceof b220) {
                        arrayList.add(obj);
                    }
                }
                e6xVar.m(null, new efi(e020Var2.b, j3, j4, arrayList.size(), arrayList.size()));
            }
            return vo6Var;
        }
        return Unit.a;
    }

    @Override // defpackage.jcg
    public Bitmap e(BitmapFactory.Options options) {
        return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.a) this.e).b().getFileDescriptor(), null, options);
    }

    public void f() {
        k930 k930Var = (k930) this.d;
        zgj zgjVar = (zgj) this.e;
        try {
            lag lagVarU = ((k930) this.c).u();
            zgjVar.debug("Loaded old identity: " + lagVarU);
            String str = lagVarU.a;
            if (str != null) {
                ((c9j) k930Var.d).t("user_id", str);
            }
            String str2 = lagVarU.b;
            if (str2 != null) {
                ((c9j) k930Var.d).t("device_id", str2);
            }
        } catch (Exception e) {
            zgjVar.error("Unable to migrate file identity storage: " + e.getMessage());
        }
    }

    public boolean h(d40 d40Var, y60 y60Var) {
        Object fctVar;
        ofy ofyVar = (ofy) this.d;
        laz lazVarF = ofyVar.f((lm) this.e);
        h40 h40Var = d40Var.b;
        g40 g40Var = h40Var.e;
        long j = h40Var.a;
        boolean z = false;
        if (j == 0) {
            lazVarF.b("false - no map canonical id");
        } else if (y60Var == null) {
            lazVarF.b("false - no trail");
        } else {
            if (g40Var == null) {
                lazVarF.b("false - no trailId");
                return false;
            }
            long j2 = g40Var.a;
            try {
                ect ectVar = gct.c;
                fctVar = (t60) gn1.U(h.b, new pa1(this, j2, null, (byte) 29));
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB == null) {
                t60 t60Var = (t60) fctVar;
                if (t60Var != null) {
                    y60 y60Var2 = t60Var.f;
                    long j3 = y60Var2.d;
                    if (j3 == 0) {
                        lazVarF.b("false - no trail map canonical id");
                    } else {
                        if (g40Var != null && g40Var.a == y60Var2.b) {
                            lazVarF.b("true - Map Trail Id matches Retrieved Trail Id");
                        } else if (j3 == j) {
                            lazVarF.b("true - Retrieved Trail Map Id matches Map Id");
                        } else {
                            lazVarF.b("false - Trail does not match matches");
                        }
                        z = true;
                    }
                }
            } else {
                tfj.k(ofyVar.a(), "RecorderContentManagerMapVerifierStrategy", cy3.i(j2, "Unable to retrieve Trail for id: ", " - ", thB.getMessage()), null, null, null, 28);
                lazVarF.b("false - no trail found");
            }
        }
        lazVarF.i();
        return z;
    }

    public c1j i(h1j h1jVar) {
        h1jVar.getClass();
        int i = ngl.a[h1jVar.ordinal()];
        if (i == 1) {
            return (c1j) this.c;
        }
        if (i == 2) {
            return (c1j) this.e;
        }
        if (i == 3) {
            return (c1j) this.d;
        }
        k530.a();
        return null;
    }

    public List j() {
        return (List) this.d;
    }

    public eo4 k() {
        return (eo4) this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(yk6 yk6Var) {
        tdn tdnVar;
        Object objA;
        if (yk6Var instanceof tdn) {
            tdnVar = (tdn) yk6Var;
            int i = tdnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                tdnVar.k = i - Level.ALL_INT;
            } else {
                tdnVar = new tdn(this, yk6Var);
            }
        } else {
            tdnVar = new tdn(this, yk6Var);
        }
        Object obj = tdnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tdnVar.k;
        Continuation continuation = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.e;
            qm7 qm7Var = new qm7(this, continuation, b);
            nm9 nm9Var = new nm9(2, continuation, (byte) 27);
            tdnVar.h = this;
            tdnVar.k = 1;
            objA = yzaVar.a(qm7Var, nm9Var, tdnVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = tdnVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        this.getClass();
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new wdn((ndn) objA);
        }
        y.i("NotificationsRepository", "Unable to fetch notifications", thB);
        return vdn.b;
    }

    public int m() {
        if (r().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((qok) CollectionsKt.U(r().a)).a) - ((long) r().h);
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    @Override // defpackage.jcg
    public int n() throws Throwable {
        ArrayList arrayList = (ArrayList) this.d;
        com.bumptech.glide.load.data.a aVar = (com.bumptech.glide.load.data.a) this.e;
        lwh lwhVar = (lwh) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qbg qbgVar = (qbg) arrayList.get(i);
            ijs ijsVar = null;
            try {
                ijs ijsVar2 = new ijs(new FileInputStream(aVar.b().getFileDescriptor()), lwhVar);
                try {
                    int iA = qbgVar.a(ijsVar2, lwhVar);
                    ijsVar2.b();
                    aVar.b();
                    if (iA != -1) {
                        return iA;
                    }
                } catch (Throwable th) {
                    th = th;
                    ijsVar = ijsVar2;
                    if (ijsVar != null) {
                        ijsVar.b();
                    }
                    aVar.b();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return -1;
    }

    public boolean o() {
        return ((xs4) this.d).j();
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        Object obj;
        switch (this.b) {
            case 11:
                m45 m45Var = (m45) this.c;
                vke vkeVar = new vke(m45Var, (byte) 7);
                if (egj.S()) {
                    vkeVar.run();
                } else {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    oo3.D("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new w0v(vkeVar, countDownLatch, (byte) 11)));
                    try {
                        if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("Timeout to wait main thread execution");
                        }
                    } catch (InterruptedException e) {
                        throw new InterruptedRuntimeException(e);
                    }
                }
                n54 n54Var = (n54) m45Var.f;
                if (n54Var != null) {
                    synchronized (n54Var.b) {
                        try {
                            n54Var.e.removeCallbacksAndMessages("retry_token");
                            int iOrdinal = n54Var.o.ordinal();
                            if (iOrdinal == 0) {
                                n54Var.o = m54.SHUTDOWN;
                                obj = dfg.d;
                            } else {
                                if (iOrdinal == 1) {
                                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                                }
                                if (iOrdinal == 2 || iOrdinal == 3) {
                                    n54Var.o = m54.SHUTDOWN;
                                    n54.a(n54Var.q);
                                    n54Var.p = dl5.G(new pe(n54Var, (byte) 29));
                                }
                                obj = n54Var.p;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    obj = dfg.d;
                }
                obj.getClass();
                synchronized (m45Var.b) {
                    m45Var.c = null;
                    m45Var.d = obj;
                    ((HashMap) m45Var.h).clear();
                    ((HashSet) m45Var.i).clear();
                    Unit unit = Unit.a;
                }
                m45Var.f = null;
                m45Var.g = null;
                return;
            default:
                ((n4r) this.e).e = null;
                ArrayList arrayList = (ArrayList) this.c;
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((i34) this.d).l((p14) it.next());
                }
                arrayList.clear();
                return;
        }
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 11:
                m45 m45Var = (m45) this.c;
                m45Var.f = (n54) this.d;
                m45Var.g = cb60.z((Context) this.e);
                break;
            default:
                ((n4r) this.e).e = null;
                break;
        }
    }

    public boolean p() {
        return !r().a.isEmpty();
    }

    public int q() {
        if (r().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((qok) CollectionsKt.d0(r().a)).a) + ((long) r().h);
        long jY = ((long) y()) - 1;
        if (j > jY) {
            j = jY;
        }
        return (int) j;
    }

    public vzo r() {
        vzo vzoVar = (vzo) this.d;
        if (vzoVar != null) {
            return vzoVar;
        }
        Intrinsics.l("layoutInfo");
        throw null;
    }

    @Override // defpackage.jcg
    public ImageHeaderParser$ImageType s() throws Throwable {
        ArrayList arrayList = (ArrayList) this.d;
        com.bumptech.glide.load.data.a aVar = (com.bumptech.glide.load.data.a) this.e;
        lwh lwhVar = (lwh) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qbg qbgVar = (qbg) arrayList.get(i);
            ijs ijsVar = null;
            try {
                ijs ijsVar2 = new ijs(new FileInputStream(aVar.b().getFileDescriptor()), lwhVar);
                try {
                    ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = qbgVar.c(ijsVar2);
                    ijsVar2.b();
                    aVar.b();
                    if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                        return imageHeaderParser$ImageTypeC;
                    }
                } catch (Throwable th) {
                    th = th;
                    ijsVar = ijsVar2;
                    if (ijsVar != null) {
                        ijsVar.b();
                    }
                    aVar.b();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public qaj t() {
        return (qaj) ((xvh) this.e).getValue();
    }

    public String toString() {
        switch (this.b) {
            case 18:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append(CoreConstants.CURLY_LEFT);
                ijc ijcVar = (ijc) ((ijc) this.d).c;
                String str = "";
                while (ijcVar != null) {
                    Object obj = ijcVar.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    ijcVar = (ijc) ijcVar.c;
                    str = ", ";
                }
                sb.append(CoreConstants.CURLY_RIGHT);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public int u() {
        if (r().a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((qok) CollectionsKt.d0(r().a)).j + r().b) + r().c) - r().g);
    }

    public int v() {
        if (r().a.isEmpty()) {
            return 0;
        }
        int i = ((qok) CollectionsKt.U(r().a)).j + (-r().f);
        return Math.abs(i <= 0 ? i : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(String str, yk6 yk6Var) {
        udn udnVar;
        Object objA;
        if (yk6Var instanceof udn) {
            udnVar = (udn) yk6Var;
            int i = udnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                udnVar.k = i - Level.ALL_INT;
            } else {
                udnVar = new udn(this, yk6Var);
            }
        } else {
            udnVar = new udn(this, yk6Var);
        }
        Object obj = udnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = udnVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.e;
            rm7 rm7Var = new rm7(this, str, continuation, (byte) 3);
            nm9 nm9Var = new nm9(2, continuation, (byte) 28);
            udnVar.h = this;
            udnVar.k = 1;
            objA = yzaVar.a(rm7Var, nm9Var, udnVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = udnVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        this.getClass();
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new wdn((ndn) objA);
        }
        y.i("NotificationsRepository", "Unable to fetch notifications", thB);
        return vdn.b;
    }

    public vge x() {
        return (vge) this.e;
    }

    public int y() {
        return ((Number) ((bg) this.c).invoke()).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object z(klz klzVar, j3h j3hVar, yk6 yk6Var) {
        vhf vhfVar;
        s9 s9Var = (s9) this.c;
        if (yk6Var instanceof vhf) {
            vhfVar = (vhf) yk6Var;
            int i = vhfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vhfVar.k = i - Level.ALL_INT;
            } else {
                vhfVar = new vhf(this, yk6Var);
            }
        } else {
            vhfVar = new vhf(this, yk6Var);
        }
        Object objQ = vhfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vhfVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objQ);
            ast astVar = (ast) this.d;
            tmk tmkVarN = zti.N(astVar.v, new wrt(astVar, klzVar.b, continuation, (byte) 1));
            vhfVar.h = j3hVar;
            vhfVar.k = 1;
            objQ = p45.q(tmkVarN, vhfVar);
            if (objQ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3hVar = vhfVar.h;
            hzg.W(objQ);
        }
        fet fetVar = (fet) objQ;
        if (fetVar == null) {
            return Unit.a;
        }
        wq10 user = fetVar.getUser();
        Long l = user != null ? new Long(user.getRemoteId()) : null;
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        if (l != null && l.longValue() == jP) {
            tfj tfjVar = (tfj) this.e;
            String strJ = d6e.j(fetVar.getLocalId(), "Editing owned review ", " for ");
            String strI = d6e.i(fetVar.getAssociatedRecordingRemoteId(), "recording ");
            Unit unit = Unit.a;
            tfj.b(tfjVar, "HandleTrailActionUC", strJ.concat(strI), null, 12);
            j3hVar.y(new shf(fetVar));
        } else {
            tfj tfjVar2 = (tfj) this.e;
            String strF = coi.f(l, "Skipping editing of unowned review: ", ServerSentEventKt.SPACE);
            ws10 ws10Var2 = s9Var.a.k;
            ws10Var2.getClass();
            String str = "vs logged in user " + Long.valueOf(ws10Var2.p());
            Unit unit2 = Unit.a;
            tfj.h(tfjVar2, "HandleTrailActionUC", strF.concat(str), null, null, null, 28);
        }
        return Unit.a;
    }

    @Override // defpackage.jcg
    public void g() {
    }

    public vge(k930 k930Var, k930 k930Var2, zgj zgjVar) {
        this.b = (byte) 7;
        k930Var.getClass();
        zgjVar.getClass();
        this.c = k930Var;
        this.d = k930Var2;
        this.e = zgjVar;
    }

    public vge(wvh wvhVar, tfj tfjVar) {
        this.b = HttpConstants.CR;
        wvhVar.getClass();
        tfjVar.getClass();
        this.c = wvhVar;
        this.d = tfjVar;
        this.e = myh.a(f2i.NONE, new rog(this, (byte) 26));
    }

    public vge(to6 to6Var, yvx yvxVar, hgc hgcVar) {
        this.b = (byte) 9;
        to6Var.getClass();
        yvxVar.getClass();
        hgcVar.getClass();
        this.c = to6Var;
        this.d = yvxVar;
        this.e = hgcVar;
    }

    public vge(ydn ydnVar, hm2 hm2Var, yza yzaVar) {
        this.b = (byte) 21;
        ydnVar.getClass();
        hm2Var.getClass();
        yzaVar.getClass();
        this.c = ydnVar;
        this.d = hm2Var;
        this.e = yzaVar;
    }

    public vge(yza yzaVar, gy10 gy10Var, ofy ofyVar) {
        this.b = (byte) 4;
        yzaVar.getClass();
        gy10Var.getClass();
        ofyVar.getClass();
        this.c = yzaVar;
        this.d = gy10Var;
        this.e = ofyVar;
    }

    public vge(IAllTrailsService iAllTrailsService, yct yctVar, q0b q0bVar) {
        this.b = (byte) 3;
        iAllTrailsService.getClass();
        yctVar.getClass();
        this.c = iAllTrailsService;
        this.d = yctVar;
        this.e = q0bVar;
    }

    public vge(zzi zziVar, b7j b7jVar, io6 io6Var) {
        this.b = (byte) 12;
        zziVar.getClass();
        b7jVar.getClass();
        io6Var.getClass();
        this.c = b7jVar;
        this.d = io6Var;
        this.e = ((v78) zziVar).d.Q();
    }

    public vge(hys hysVar, n27 n27Var, zrv zrvVar) {
        this.b = (byte) 24;
        hysVar.getClass();
        n27Var.getClass();
        zrvVar.getClass();
        this.c = hysVar;
        this.d = n27Var;
        this.e = zrvVar;
    }

    public vge(UserDatabase userDatabase, sfk sfkVar, io6 io6Var) {
        this.b = (byte) 1;
        userDatabase.getClass();
        sfkVar.getClass();
        io6Var.getClass();
        this.c = userDatabase;
        this.d = sfkVar;
        this.e = io6Var;
    }

    public vge(ijc ijcVar) {
        this.b = (byte) 27;
        this.c = ijcVar;
        e6x e6xVarO = al6.O(null);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
    }

    public vge(xst xstVar, bkt bktVar, hz0 hz0Var) {
        this.b = (byte) 15;
        xstVar.getClass();
        bktVar.getClass();
        hz0Var.getClass();
        this.c = xstVar;
        this.d = bktVar;
        this.e = hz0Var;
    }

    public vge(ti00 ti00Var, ofy ofyVar) {
        this.b = (byte) 29;
        ti00Var.getClass();
        ofyVar.getClass();
        this.c = ti00Var;
        this.d = ofyVar;
        this.e = new lm((byte) 1);
    }

    public vge(s9 s9Var, ast astVar, tfj tfjVar) {
        this.b = (byte) 5;
        s9Var.getClass();
        astVar.getClass();
        tfjVar.getClass();
        this.c = s9Var;
        this.d = astVar;
        this.e = tfjVar;
    }

    public vge(byte b) {
        this.b = b;
        switch (b) {
            case 19:
                b1j b1jVar = b1j.c;
                this.c = b1jVar;
                this.d = b1jVar;
                this.e = b1jVar;
                break;
        }
    }

    public vge(h6s h6sVar) {
        this.b = (byte) 20;
        this.c = new a92(0);
        this.d = new xs4((byte) 9);
        this.e = new nam(this, h6sVar, (byte) 17);
    }

    public vge(n030 n030Var, Context context) {
        this.b = (byte) 10;
        this.c = n030Var;
        this.d = context;
        this.e = myh.b(new rog(this, (byte) 1));
    }

    public vge(wu7 wu7Var, vo5 vo5Var, io6 io6Var, pbu pbuVar) {
        this.b = (byte) 2;
        wu7Var.getClass();
        io6Var.getClass();
        pbuVar.getClass();
        this.c = wu7Var;
        this.d = io6Var;
        this.e = pbuVar;
    }

    public vge(bg bgVar) {
        this.b = (byte) 22;
        this.c = bgVar;
    }

    public vge(eo4 eo4Var, List list, vge vgeVar) {
        this.b = (byte) 25;
        eo4Var.getClass();
        list.getClass();
        this.c = eo4Var;
        this.d = list;
        this.e = vgeVar;
    }

    public vge(m45 m45Var, n54 n54Var, Context context) {
        this.b = (byte) 11;
        this.c = m45Var;
        this.d = n54Var;
        this.e = context;
    }

    public vge(phm phmVar, ga6 ga6Var, hz0 hz0Var) {
        this.b = (byte) 23;
        hz0Var.getClass();
        this.c = phmVar;
        this.d = ga6Var;
        this.e = hz0Var;
    }

    public vge(n4r n4rVar, ArrayList arrayList, i34 i34Var) {
        this.b = (byte) 26;
        this.e = n4rVar;
        this.c = arrayList;
        this.d = i34Var;
    }

    public vge(yge ygeVar) {
        final byte b = 0;
        this.b = (byte) 0;
        ygeVar.getClass();
        this.c = ygeVar;
        this.d = new zqi(new Function0(this) { // from class: uge
            public final /* synthetic */ vge c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                vge vgeVar = this.c;
                switch (b2) {
                    case 0:
                        yge ygeVar2 = (yge) vgeVar.c;
                        g0r g0rVar = ygeVar2.d;
                        Resources resources = g0rVar.b;
                        String string = resources.getString(R.string.pref_email_subscribed);
                        string.getClass();
                        String string2 = resources.getString(R.string.preference_key_email_preferences);
                        string2.getClass();
                        g0rVar.k(string2, string);
                        y.e("GdprEmailSignupFragmentViewModel", "Marking user for sync");
                        ba20 ba20Var = ygeVar2.f;
                        ba20Var.getClass();
                        new vf3(new u920(ba20Var, (byte) 0), (byte) 2).E(tvu.a).b(new c9j("GdprEmailSignupFragmentViewModel", "Error setting user subscription preference", new fm2(ygeVar2, (byte) 2)));
                        d0e d0eVar = ygeVar2.c;
                        d0eVar.getClass();
                        cl20 cl20Var = d0eVar.d;
                        ((wge) d0eVar.c).getClass();
                        cl20Var.b(xge.b);
                        break;
                    default:
                        d0e d0eVar2 = ((yge) vgeVar.c).c;
                        d0eVar2.getClass();
                        cl20 cl20Var2 = d0eVar2.d;
                        ((wge) d0eVar2.c).getClass();
                        cl20Var2.b(xge.c);
                        break;
                }
                return Unit.a;
            }
        });
        final byte b2 = 1;
        this.e = new zqi(new Function0(this) { // from class: uge
            public final /* synthetic */ vge c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                vge vgeVar = this.c;
                switch (b3) {
                    case 0:
                        yge ygeVar2 = (yge) vgeVar.c;
                        g0r g0rVar = ygeVar2.d;
                        Resources resources = g0rVar.b;
                        String string = resources.getString(R.string.pref_email_subscribed);
                        string.getClass();
                        String string2 = resources.getString(R.string.preference_key_email_preferences);
                        string2.getClass();
                        g0rVar.k(string2, string);
                        y.e("GdprEmailSignupFragmentViewModel", "Marking user for sync");
                        ba20 ba20Var = ygeVar2.f;
                        ba20Var.getClass();
                        new vf3(new u920(ba20Var, (byte) 0), (byte) 2).E(tvu.a).b(new c9j("GdprEmailSignupFragmentViewModel", "Error setting user subscription preference", new fm2(ygeVar2, (byte) 2)));
                        d0e d0eVar = ygeVar2.c;
                        d0eVar.getClass();
                        cl20 cl20Var = d0eVar.d;
                        ((wge) d0eVar.c).getClass();
                        cl20Var.b(xge.b);
                        break;
                    default:
                        d0e d0eVar2 = ((yge) vgeVar.c).c;
                        d0eVar2.getClass();
                        cl20 cl20Var2 = d0eVar2.d;
                        ((wge) d0eVar2.c).getClass();
                        cl20Var2.b(xge.c);
                        break;
                }
                return Unit.a;
            }
        });
    }

    public vge(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, lwh lwhVar) {
        this.b = (byte) 8;
        mcj.I(lwhVar, "Argument must not be null");
        this.c = lwhVar;
        this.d = arrayList;
        this.e = new com.bumptech.glide.load.data.a(parcelFileDescriptor);
    }

    public vge(d7w d7wVar, w6w w6wVar, LinkedHashMap linkedHashMap) {
        this.b = (byte) 16;
        d7wVar.getClass();
        this.c = d7wVar;
        this.d = w6wVar;
        this.e = linkedHashMap;
    }

    public vge(final f7k f7kVar) {
        this.b = (byte) 14;
        ho8 ho8Var = new ho8() { // from class: r6k
            @Override // defpackage.ho8
            public final void onStop(l8i l8iVar) {
                if (((Boolean) f7kVar.k.b.getValue()).booleanValue()) {
                    this.c = u6k.EndPreviewShowUpsell;
                }
            }
        };
        this.d = ho8Var;
        var.j.g.a(ho8Var);
        this.e = new t6k(f7kVar, this, (byte) 0);
    }

    public vge(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.b = (byte) 6;
        this.d = arrayDeque;
        this.c = bufferedReader;
    }
}
