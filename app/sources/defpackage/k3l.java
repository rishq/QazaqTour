package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.RemoteException;
import android.util.Size;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.webkit.WebView;
import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.mapbox.common.TileStore;
import com.mapbox.maps.OfflineManager;
import dagger.android.support.a;
import io.netty.handler.codec.http.HttpConstants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3l implements p61, lo50 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public k3l(g24 g24Var, vi9 vi9Var, qy3 qy3Var) {
        Size size;
        this.b = (byte) 0;
        xsx xsxVar = new xsx();
        Size size2 = null;
        this.h = null;
        this.e = new j3l();
        this.g = qy3Var;
        Size[] sizeArrJ = g24Var.c().j(34);
        if (sizeArrJ == null) {
            chj.F("MeteringRepeating", "Can not get output size list.");
            size = new Size(0, 0);
        } else {
            if (xsxVar.a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                ArrayList arrayList = new ArrayList();
                for (Size size3 : sizeArrJ) {
                    if (xsx.c.compare(size3, xsx.b) >= 0) {
                        arrayList.add(size3);
                    }
                }
                sizeArrJ = (Size[]) arrayList.toArray(new Size[0]);
            }
            List listAsList = Arrays.asList(sizeArrJ);
            Collections.sort(listAsList, new p((byte) 22));
            Size sizeE = vi9Var.e();
            long jMin = Math.min(((long) sizeE.getWidth()) * ((long) sizeE.getHeight()), 307200L);
            int length = sizeArrJ.length;
            int i = 0;
            while (i < length) {
                Size size4 = sizeArrJ[i];
                long width = ((long) size4.getWidth()) * ((long) size4.getHeight());
                if (width == jMin) {
                    size = size4;
                } else if (width <= jMin) {
                    i++;
                    size2 = size4;
                } else if (size2 != null) {
                    size = size2;
                }
            }
            size = (Size) listAsList.get(0);
        }
        this.f = size;
        chj.D("MeteringRepeating", "MeteringSession SurfaceTexture size: " + size);
        this.d = g();
    }

    public static xl8 C(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                k530.n(fbu.f(i3, "Invalid value size: "));
                return null;
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = va20.b;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new xl8(map);
    }

    public static String J(double d) {
        return d == 0.0d ? String.valueOf((int) d) : String.format(Locale.getDefault(), "%.0f", Arrays.copyOf(new Object[]{Float.valueOf((float) d)}, 1));
    }

    public static void O(xl8 xl8Var, DataOutputStream dataOutputStream) {
        Set<Map.Entry> setEntrySet = xl8Var.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public static z270 S(x0 x0Var, o160 o160Var, z270 z270Var, tg40 tg40Var) {
        ci40 ci40VarN1 = x0Var.N1();
        int iD = x0Var.d();
        Object objF = ci40VarN1.o() ? null : ci40VarN1.f(iD);
        if (!x0Var.U1() && !ci40VarN1.o()) {
            tg40 tg40VarD = ci40VarN1.d(iD, tg40Var, false);
            x0Var.L1();
            int i = vi50.a;
            tg40VarD.getClass();
        }
        for (int i2 = 0; i2 < o160Var.size(); i2++) {
            z270 z270Var2 = (z270) o160Var.get(i2);
            if (V(z270Var2, objF, x0Var.U1(), x0Var.D1(), x0Var.F1())) {
                return z270Var2;
            }
        }
        if (o160Var.isEmpty() && z270Var != null && V(z270Var, objF, x0Var.U1(), x0Var.D1(), x0Var.F1())) {
            return z270Var;
        }
        return null;
    }

    public static boolean V(z270 z270Var, Object obj, boolean z, int i, int i2) {
        if (!z270Var.a.equals(obj)) {
            return false;
        }
        int i3 = z270Var.b;
        if (z) {
            return i3 == i && z270Var.c == i2;
        }
        return i3 == -1 && z270Var.e == -1;
    }

    public static ark h(zhq zhqVar, sfg sfgVar, ark arkVar, suy suyVar) {
        m2b m2bVar = (m2b) zhqVar;
        avy avyVarL = m2bVar.l();
        int i = m2bVar.i();
        Object objL = avyVarL.p() ? null : avyVarL.l(i);
        int iB = (m2bVar.x() || avyVarL.p()) ? -1 : avyVarL.f(i, suyVar, false).b(va20.Q(m2bVar.j()) - suyVar.e);
        for (int i2 = 0; i2 < sfgVar.size(); i2++) {
            ark arkVar2 = (ark) sfgVar.get(i2);
            if (r(arkVar2, objL, m2bVar.x(), m2bVar.f(), m2bVar.g(), iB)) {
                return arkVar2;
            }
        }
        if (sfgVar.isEmpty() && arkVar != null && r(arkVar, objL, m2bVar.x(), m2bVar.f(), m2bVar.g(), iB)) {
            return arkVar;
        }
        return null;
    }

    public static boolean r(ark arkVar, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = arkVar.a;
        int i4 = arkVar.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && arkVar.c == i2) {
            return true;
        }
        return !z && i4 == -1 && arkVar.e == i3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object A(long j, yk6 yk6Var) {
        ko9 ko9Var;
        if (yk6Var instanceof ko9) {
            ko9Var = (ko9) yk6Var;
            int i = ko9Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ko9Var.j = i - Level.ALL_INT;
            } else {
                ko9Var = new ko9(this, yk6Var);
            }
        } else {
            ko9Var = new ko9(this, yk6Var);
        }
        Object obj = ko9Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ko9Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            nt3 nt3Var = (nt3) this.h;
            String strD = ((ho3) this.g).d(j);
            ko9Var.j = 1;
            if (nt3Var.a(strD, ko9Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:43:0x012c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0158  */
    /* JADX WARN: Code duplicated, block: B:50:0x0166  */
    /* JADX WARN: Code duplicated, block: B:53:0x0184  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00e7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0166, please report this as an issue */
    public Object B(yk6 yk6Var) {
        jik jikVar;
        List list;
        List list2;
        List list3;
        Object obj;
        Throwable thB;
        y9a y9aVar;
        List list4;
        k3l k3lVar;
        Object objK0;
        List list5;
        List list6;
        List list7;
        l1o l1oVar;
        List list8;
        List list9;
        List list10;
        l1o l1oVar2;
        Object obj2;
        Throwable thB2;
        y9a y9aVar2;
        aty atyVar;
        List listM0;
        aty atyVar2;
        if (yk6Var instanceof jik) {
            jikVar = (jik) yk6Var;
            int i = jikVar.n;
            if ((i & Level.ALL_INT) != 0) {
                jikVar.n = i - Level.ALL_INT;
            } else {
                jikVar = new jik(this, yk6Var);
            }
        } else {
            jikVar = new jik(this, yk6Var);
        }
        Object objK1 = jikVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jikVar.n;
        byte b = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            ArrayList arrayListY = rr4.y(objK1);
            io6 io6Var = (io6) this.d;
            kik kikVar = new kik(this, continuation, (byte) 0);
            jikVar.h = arrayListY;
            jikVar.n = 1;
            Object objK2 = ln1.K0(io6Var, kikVar, jikVar);
            if (objK2 != vo6Var) {
                list = arrayListY;
                objK1 = objK2;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            list = jikVar.h;
            hzg.W(objK1);
        } else {
            if (i2 == 2) {
                List list11 = jikVar.i;
                List list12 = jikVar.h;
                hzg.W(objK1);
                list2 = list11;
                list3 = list12;
                obj = ((gct) objK1).b;
                thB = gct.b(obj);
                if (thB != null) {
                    list3.add("Style packs unavailable: " + thB.getMessage());
                }
                y9aVar = y9a.b;
                if (obj instanceof fct) {
                    obj = y9aVar;
                }
                list4 = (List) obj;
                io6 io6Var2 = (io6) this.d;
                k3lVar = this;
                n0j n0jVar = new n0j(k3lVar, list2, list3, continuation, (byte) 17);
                jikVar.h = list3;
                jikVar.i = list2;
                jikVar.j = list4;
                jikVar.n = 3;
                objK0 = ln1.K0(io6Var2, n0jVar, jikVar);
                if (objK0 != vo6Var) {
                    list5 = list4;
                    list6 = list2;
                    list7 = list3;
                    objK1 = objK0;
                    l1oVar = (l1o) objK1;
                    io6 io6Var3 = (io6) k3lVar.d;
                    ewj ewjVar = new ewj(k3lVar, continuation, (byte) 15);
                    jikVar.h = list7;
                    jikVar.i = list6;
                    jikVar.j = list5;
                    jikVar.k = l1oVar;
                    jikVar.n = 4;
                    objK1 = ln1.K0(io6Var3, ewjVar, jikVar);
                    if (objK1 != vo6Var) {
                        list8 = list5;
                        list9 = list6;
                        list10 = list7;
                        l1oVar2 = l1oVar;
                    }
                }
                return vo6Var;
            }
            if (i2 == 3) {
                list5 = jikVar.j;
                list6 = jikVar.i;
                list7 = jikVar.h;
                hzg.W(objK1);
                k3lVar = this;
                l1oVar = (l1o) objK1;
                io6 io6Var4 = (io6) k3lVar.d;
                ewj ewjVar2 = new ewj(k3lVar, continuation, (byte) 15);
                jikVar.h = list7;
                jikVar.i = list6;
                jikVar.j = list5;
                jikVar.k = l1oVar;
                jikVar.n = 4;
                objK1 = ln1.K0(io6Var4, ewjVar2, jikVar);
                if (objK1 != vo6Var) {
                    list8 = list5;
                    list9 = list6;
                    list10 = list7;
                    l1oVar2 = l1oVar;
                }
                return vo6Var;
            }
            if (i2 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1o l1oVar3 = jikVar.k;
            List list13 = jikVar.j;
            List list14 = jikVar.i;
            list10 = jikVar.h;
            hzg.W(objK1);
            list8 = list13;
            list9 = list14;
            k3lVar = this;
            l1oVar2 = l1oVar3;
        }
        obj2 = ((gct) objK1).b;
        thB2 = gct.b(obj2);
        if (thB2 != null) {
            list10.add("Storage probe failed: " + thB2.getMessage());
        }
        y9aVar2 = y9a.b;
        if (obj2 instanceof fct) {
            obj2 = y9aVar2;
        }
        List list15 = (List) obj2;
        k3l k3lVar2 = k3lVar;
        List list16 = list10;
        Instant instantNow = Instant.now();
        instantNow.getClass();
        atyVar = (aty) k3lVar2.g;
        synchronized (atyVar.b) {
            listM0 = CollectionsKt.M0(atyVar.c);
        }
        atyVar2 = (aty) k3lVar2.g;
        synchronized (atyVar2.b) {
            int i3 = atyVar2.d;
        }
        return new sik(instantNow, list9, list8, l1oVar2, list15, listM0, i3, list16);
        Object obj3 = ((gct) objK1).b;
        Throwable thB3 = gct.b(obj3);
        if (thB3 != null) {
            list.add("Tile regions unavailable: " + thB3.getMessage());
        }
        y9a y9aVar3 = y9a.b;
        if (obj3 instanceof fct) {
            obj3 = y9aVar3;
        }
        List list17 = (List) obj3;
        io6 io6Var5 = (io6) this.c;
        kik kikVar2 = new kik(this, continuation, b);
        jikVar.h = list;
        jikVar.i = list17;
        jikVar.n = 2;
        Object objK3 = ln1.K0(io6Var5, kikVar2, jikVar);
        if (objK3 != vo6Var) {
            list2 = list17;
            list3 = list;
            objK1 = objK3;
            obj = ((gct) objK1).b;
            thB = gct.b(obj);
            if (thB != null) {
                list3.add("Style packs unavailable: " + thB.getMessage());
            }
            y9aVar = y9a.b;
            if (obj instanceof fct) {
                obj = y9aVar;
            }
            list4 = (List) obj;
            io6 io6Var6 = (io6) this.d;
            k3lVar = this;
            n0j n0jVar2 = new n0j(k3lVar, list2, list3, continuation, (byte) 17);
            jikVar.h = list3;
            jikVar.i = list2;
            jikVar.j = list4;
            jikVar.n = 3;
            objK0 = ln1.K0(io6Var6, n0jVar2, jikVar);
            if (objK0 != vo6Var) {
                list5 = list4;
                list6 = list2;
                list7 = list3;
                objK1 = objK0;
                l1oVar = (l1o) objK1;
                io6 io6Var7 = (io6) k3lVar.d;
                ewj ewjVar3 = new ewj(k3lVar, continuation, (byte) 15);
                jikVar.h = list7;
                jikVar.i = list6;
                jikVar.j = list5;
                jikVar.k = l1oVar;
                jikVar.n = 4;
                objK1 = ln1.K0(io6Var7, ewjVar3, jikVar);
                if (objK1 != vo6Var) {
                    list8 = list5;
                    list9 = list6;
                    list10 = list7;
                    l1oVar2 = l1oVar;
                    obj2 = ((gct) objK1).b;
                    thB2 = gct.b(obj2);
                    if (thB2 != null) {
                        list10.add("Storage probe failed: " + thB2.getMessage());
                    }
                    y9aVar2 = y9a.b;
                    if (obj2 instanceof fct) {
                        obj2 = y9aVar2;
                    }
                    List list18 = (List) obj2;
                    k3l k3lVar3 = k3lVar;
                    List list19 = list10;
                    Instant instantNow2 = Instant.now();
                    instantNow2.getClass();
                    atyVar = (aty) k3lVar3.g;
                    synchronized (atyVar.b) {
                        listM0 = CollectionsKt.M0(atyVar.c);
                        atyVar2 = (aty) k3lVar3.g;
                        synchronized (atyVar2.b) {
                            int i4 = atyVar2.d;
                            return new sik(instantNow2, list9, list8, l1oVar2, list18, listM0, i4, list19);
                        }
                    }
                }
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(yk6 yk6Var) {
        lik likVar;
        if (yk6Var instanceof lik) {
            likVar = (lik) yk6Var;
            int i = likVar.j;
            if ((i & Level.ALL_INT) != 0) {
                likVar.j = i - Level.ALL_INT;
            } else {
                likVar = new lik(this, yk6Var);
            }
        } else {
            likVar = new lik(this, yk6Var);
        }
        Object objO = likVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = likVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            likVar.j = 1;
            d74 d74Var = new d74(1, ozg.b(likVar));
            d74Var.q();
            new OfflineManager().getAllStylePacks(new vwh(d74Var, this));
            objO = d74Var.o();
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        return ((gct) objO).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(yk6 yk6Var) {
        mik mikVar;
        if (yk6Var instanceof mik) {
            mikVar = (mik) yk6Var;
            int i = mikVar.j;
            if ((i & Level.ALL_INT) != 0) {
                mikVar.j = i - Level.ALL_INT;
            } else {
                mikVar = new mik(this, yk6Var);
            }
        } else {
            mikVar = new mik(this, yk6Var);
        }
        Object objO = mikVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mikVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            mikVar.j = 1;
            d74 d74Var = new d74(1, ozg.b(mikVar));
            d74Var.q();
            ((TileStore) ((v2y) this.h).getValue()).getAllTileRegions(new nik(d74Var, this));
            objO = d74Var.o();
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        return ((gct) objO).b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public Object F(lvw lvwVar, String str, kpc kpcVar, yk6 yk6Var) throws Throwable {
        n8t n8tVar;
        String str2;
        lvw lvwVar2;
        lvw lvwVar3;
        String str3;
        Object obj;
        lvw lvwVar4;
        kpc kpcVar2;
        lvw lvwVar5;
        String str4;
        Object objA;
        lvw lvwVar6;
        Object v30Var;
        if (yk6Var instanceof n8t) {
            n8tVar = (n8t) yk6Var;
            int i = n8tVar.p;
            if ((i & Level.ALL_INT) != 0) {
                n8tVar.p = i - Level.ALL_INT;
            } else {
                n8tVar = new n8t(this, yk6Var);
            }
        } else {
            n8tVar = new n8t(this, yk6Var);
        }
        n8t n8tVar2 = n8tVar;
        Object obj2 = n8tVar2.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n8tVar2.p;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                str2 = "resolveCanonicalIdFromSlug";
                ruw ruwVar = new ruw("resolveCanonicalIdFromSlug", lvwVar.c);
                lvw lvwVar7 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("resolveCanonicalIdFromSlug", lvwVar.a.o(), eazVar, ruwVar);
                try {
                    io6 io6Var = (io6) this.h;
                    cbq cbqVar = new cbq(this, str, continuation, (byte) 28);
                    n8tVar2.h = str;
                    n8tVar2.i = kpcVar;
                    n8tVar2.j = lvwVar;
                    n8tVar2.k = "resolveCanonicalIdFromSlug";
                    n8tVar2.l = lvwVar7;
                    n8tVar2.m = lvwVar7;
                    n8tVar2.p = 1;
                    Object objK0 = ln1.K0(io6Var, cbqVar, n8tVar2);
                    if (objK0 != vo6Var) {
                        str3 = str;
                        obj = objK0;
                        lvwVar4 = lvwVar7;
                        kpcVar2 = kpcVar;
                        lvwVar2 = lvwVar;
                        lvwVar5 = lvwVar4;
                    }
                    return vo6Var;
                } catch (Throwable th) {
                    th = th;
                    lvwVar2 = lvwVar;
                    lvwVar3 = lvwVar7;
                    str4 = str2;
                    phd.l(str4, str4, lvwVar2.a.o(), lvwVar2.b, lvwVar3.c);
                    throw th;
                }
            }
            if (i2 == 1) {
                lvw lvwVar8 = n8tVar2.m;
                lvw lvwVar9 = n8tVar2.l;
                String str5 = n8tVar2.k;
                lvw lvwVar10 = n8tVar2.j;
                kpc kpcVar3 = n8tVar2.i;
                String str6 = n8tVar2.h;
                try {
                    hzg.W(obj2);
                    lvwVar4 = lvwVar9;
                    str2 = str5;
                    str3 = str6;
                    lvwVar5 = lvwVar8;
                    obj = obj2;
                    lvwVar2 = lvwVar10;
                    kpcVar2 = kpcVar3;
                } catch (Throwable th2) {
                    th = th2;
                    lvwVar3 = lvwVar9;
                    str4 = str5;
                    lvwVar2 = lvwVar10;
                }
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lvwVar3 = n8tVar2.l;
                str4 = n8tVar2.k;
                lvwVar6 = n8tVar2.j;
                try {
                    hzg.W(obj2);
                    objA = ((gct) obj2).b;
                    lvwVar4 = lvwVar3;
                    str2 = str4;
                    lvwVar2 = lvwVar6;
                    v30Var = objA;
                    phd.l(str2, str2, lvwVar2.a.o(), lvwVar2.b, lvwVar4.c);
                    return v30Var;
                } catch (Throwable th3) {
                    th = th3;
                    lvwVar2 = lvwVar6;
                }
            }
            phd.l(str4, str4, lvwVar2.a.o(), lvwVar2.b, lvwVar3.c);
            throw th;
            Long l = (Long) obj;
            if (l == null) {
                yza yzaVar = (yza) this.e;
                f4k f4kVar = new f4k((Object) this, (Object) str3, continuation, (byte) 16);
                wxo wxoVar = new wxo((Object) this, (Object) lvwVar5, (Object) kpcVar2, (Object) str3, (Continuation) null, (byte) 7);
                n8tVar2.h = null;
                n8tVar2.i = null;
                n8tVar2.j = lvwVar2;
                n8tVar2.k = str2;
                n8tVar2.l = lvwVar4;
                n8tVar2.m = null;
                n8tVar2.p = 2;
                objA = yzaVar.a(f4kVar, wxoVar, n8tVar2);
                if (objA != vo6Var) {
                    lvwVar6 = lvwVar2;
                    lvwVar3 = lvwVar4;
                    str4 = str2;
                    lvwVar4 = lvwVar3;
                    str2 = str4;
                    lvwVar2 = lvwVar6;
                    v30Var = objA;
                }
                return vo6Var;
            }
            ect ectVar = gct.c;
            v30Var = new v30(l.longValue());
            phd.l(str2, str2, lvwVar2.a.o(), lvwVar2.b, lvwVar4.c);
            return v30Var;
        } catch (Throwable th4) {
            th = th4;
            lvwVar3 = lvwVar4;
            str4 = str2;
            phd.l(str4, str4, lvwVar2.a.o(), lvwVar2.b, lvwVar3.c);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G(long j, Long l, yk6 yk6Var) {
        fq2 fq2Var;
        long j2;
        if (yk6Var instanceof fq2) {
            fq2Var = (fq2) yk6Var;
            int i = fq2Var.l;
            if ((i & Level.ALL_INT) != 0) {
                fq2Var.l = i - Level.ALL_INT;
            } else {
                fq2Var = new fq2(this, yk6Var);
            }
        } else {
            fq2Var = new fq2(this, yk6Var);
        }
        Object objK0 = fq2Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fq2Var.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            fo6 fo6Var = (fo6) this.e;
            if (((Boolean) fo6Var.a.getValue(fo6Var, fo6.b[0])).booleanValue()) {
                ao6 ao6Var = (ao6) this.f;
                fq2Var.i = l;
                fq2Var.h = j;
                fq2Var.l = 1;
                objK0 = ln1.K0(ao6Var.e, new wc1(ao6Var, j, continuation, (byte) 1), fq2Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                j2 = j;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = fq2Var.h;
        l = fq2Var.i;
        hzg.W(objK0);
        hjv hjvVar = (hjv) objK0;
        if (hjvVar != null) {
            if (hjvVar instanceof gjv) {
                s(iy5.Coros, j2, l);
                tfj.b((tfj) this.h, "AutoSendMapToDeviceUseCase", d6e.j(j2, "Successfully sent download map ", " to Coros"), null, 12);
            } else if (hjvVar instanceof fjv) {
                tfj.k((tfj) this.h, "AutoSendMapToDeviceUseCase", d6e.j(j2, "Failed to send download map ", " to Coros"), null, null, null, 28);
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object H(long j, Long l, yk6 yk6Var) {
        gq2 gq2Var;
        if (yk6Var instanceof gq2) {
            gq2Var = (gq2) yk6Var;
            int i = gq2Var.l;
            if ((i & Level.ALL_INT) != 0) {
                gq2Var.l = i - Level.ALL_INT;
            } else {
                gq2Var = new gq2(this, yk6Var);
            }
        } else {
            gq2Var = new gq2(this, yk6Var);
        }
        Object objD = gq2Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gq2Var.l;
        if (i2 == 0) {
            hzg.W(objD);
            iee ieeVar = (iee) this.c;
            if (((Boolean) ieeVar.a.getValue(ieeVar, iee.b[0])).booleanValue()) {
                wde wdeVar = (wde) this.d;
                gq2Var.i = l;
                gq2Var.h = j;
                gq2Var.l = 1;
                objD = wdeVar.d(j, gq2Var);
                if (objD == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = gq2Var.h;
        l = gq2Var.i;
        hzg.W(objD);
        ide ideVar = (ide) objD;
        if (Intrinsics.f(ideVar, gde.a)) {
            s(iy5.Garmin, j, l);
        } else if (Intrinsics.f(ideVar, fde.a)) {
            tfj.k((tfj) this.h, "AutoSendMapToDeviceUseCase", d6e.j(j, "Failed to send map ", " to Garmin - generic error"), null, null, null, 28);
        } else {
            if (!Intrinsics.f(ideVar, hde.a)) {
                k530.a();
                return null;
            }
            tfj.k((tfj) this.h, "AutoSendMapToDeviceUseCase", d6e.j(j, "Failed to send map ", " to Garmin - map too large"), null, null, null, 28);
        }
        return Unit.a;
    }

    public void I() {
        ((tu3) this.g).d((HashMap) this.c);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.e;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.d).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f).clear();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0062 -> B:20:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object K(java.util.List r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.cqx
            if (r0 == 0) goto L13
            r0 = r9
            cqx r0 = (defpackage.cqx) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            cqx r0 = new cqx
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2e
            java.util.Iterator r8 = r0.i
            java.util.Collection r2 = r0.h
            java.util.Collection r2 = (java.util.Collection) r2
            defpackage.hzg.W(r9)
            goto L65
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L34:
            defpackage.hzg.W(r9)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
            r2 = r9
        L43:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L75
            java.lang.Object r9 = r8.next()
            zjn r9 = (defpackage.zjn) r9
            java.lang.Object r5 = r7.d
            mq50 r5 = (defpackage.mq50) r5
            java.lang.String r9 = r9.c
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            r0.h = r6
            r0.i = r8
            r0.l = r3
            java.lang.Object r9 = r5.l(r9, r0)
            if (r9 != r1) goto L65
            return r1
        L65:
            java.io.File r9 = (java.io.File) r9
            if (r9 == 0) goto L6e
            java.lang.String r9 = r9.getPath()
            goto L6f
        L6e:
            r9 = r4
        L6f:
            if (r9 == 0) goto L43
            r2.add(r9)
            goto L43
        L75:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.K(java.util.List, yk6):java.lang.Object");
    }

    public void L(avy avyVar) {
        sfg sfgVar;
        pl1 pl1Var = new pl1(4);
        if (((sfg) this.d).isEmpty()) {
            a(pl1Var, (ark) this.g, avyVar);
            if (!Objects.equals((ark) this.h, (ark) this.g)) {
                a(pl1Var, (ark) this.h, avyVar);
            }
            if (!Objects.equals((ark) this.f, (ark) this.g) && !Objects.equals((ark) this.f, (ark) this.h)) {
                a(pl1Var, (ark) this.f, avyVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((sfg) this.d).size();
                sfgVar = (sfg) this.d;
                if (i >= size) {
                    break;
                }
                a(pl1Var, (ark) sfgVar.get(i), avyVar);
                i++;
            }
            if (!sfgVar.contains((ark) this.f)) {
                a(pl1Var, (ark) this.f, avyVar);
            }
        }
        this.e = pl1Var.d(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        if (((defpackage.jnn) r2).q(r10, r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object M(defpackage.yk6 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.M(yk6):java.lang.Object");
    }

    public w120 N() {
        pk5 pk5Var = ((e28) this.d).c;
        p28 p28Var = (p28) this.c;
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    public Object P() {
        String str = (String) this.c;
        fg50 fg50Var = (fg50) this.d;
        String str2 = (String) this.e;
        WebView webView = (WebView) this.f;
        String str3 = (String) this.g;
        gg50 gg50Var = (gg50) this.h;
        wuc wucVarC = wuc.c("Google", str);
        eu50 eu50VarO = u4u.o("javascript");
        au50 au50VarM = u4u.m(fg50Var.toString());
        eu50 eu50Var = eu50.NONE;
        if (eu50VarO == eu50Var) {
            zvz.W("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (au50VarM == null) {
            zvz.W("Omid html session error; Unable to parse creative type: ".concat(String.valueOf(fg50Var)));
            return null;
        }
        eu50 eu50VarO2 = u4u.o(str2);
        if (au50VarM == au50.VIDEO && eu50VarO2 == eu50Var) {
            zvz.W("Omid html session error; Video events owner unknown for video creative: ".concat(String.valueOf(str2)));
            return null;
        }
        eg50 eg50Var = new eg50(wucVarC, webView, str3, "", wt50.HTML);
        lp3 lp3VarB = lp3.B(au50VarM, u4u.n(gg50Var.toString()), eu50VarO, eu50VarO2, true);
        if (nn1.k.c) {
            return new lg50(new xt50(lp3VarB, eg50Var, UUID.randomUUID().toString()), eg50Var);
        }
        k530.f("Method called before OM SDK activation");
        return null;
    }

    public void Q() {
        nz3 nz3Var = (nz3) this.f;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzr zzrVarZ = zzr.Z();
            n640 n640Var = ua40.f.b;
            Context context = (Context) this.d;
            String str = (String) this.e;
            oi40 oi40Var = (oi40) this.h;
            n640Var.getClass();
            mo40 mo40Var = (mo40) new iz30(n640Var, context, zzrVarZ, str, oi40Var).d(context, false);
            this.c = mo40Var;
            if (mo40Var != null) {
                nz3Var.d = jCurrentTimeMillis;
                mo40Var.Q0(new i640((gc50) this.g, (String) this.e));
                ((mo40) this.c).G1(w2l.f1((Context) this.d, nz3Var));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public lpi R(br50 br50Var, ne20 ne20Var) {
        l050 l050Var = br50Var.a;
        this.g = l050Var;
        if (br50Var.c != null) {
            if (l050Var.d() != null) {
                br50Var.c.e.a(br50Var.a.d());
            }
            return ha50.e(br50Var.c);
        }
        l050Var.g().g = br50Var.b;
        return ((g620) this.c).x(ne20Var, null, br50Var.a);
    }

    public void T(t040 t040Var, z270 z270Var, ci40 ci40Var) {
        if (z270Var == null) {
            return;
        }
        if (ci40Var.a(z270Var.a) != -1) {
            t040Var.z(z270Var, ci40Var);
            return;
        }
        ci40 ci40Var2 = (ci40) ((l260) this.e).get(z270Var);
        if (ci40Var2 != null) {
            t040Var.z(z270Var, ci40Var2);
        }
    }

    public void U(ci40 ci40Var) {
        o160 o160Var;
        t040 t040Var = new t040(4);
        if (((o160) this.d).isEmpty()) {
            T(t040Var, (z270) this.g, ci40Var);
            if (!mz50.k((z270) this.h, (z270) this.g)) {
                T(t040Var, (z270) this.h, ci40Var);
            }
            if (!mz50.k((z270) this.f, (z270) this.g) && !mz50.k((z270) this.f, (z270) this.h)) {
                T(t040Var, (z270) this.f, ci40Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((o160) this.d).size();
                o160Var = (o160) this.d;
                if (i >= size) {
                    break;
                }
                T(t040Var, (z270) o160Var.get(i), ci40Var);
                i++;
            }
            if (!o160Var.contains((z270) this.f)) {
                T(t040Var, (z270) this.f, ci40Var);
            }
        }
        this.e = t040Var.H();
    }

    public void a(pl1 pl1Var, ark arkVar, avy avyVar) {
        if (arkVar == null) {
            return;
        }
        if (avyVar.b(arkVar.a) != -1) {
            pl1Var.g(arkVar, avyVar);
            return;
        }
        avy avyVar2 = (avy) ((hqs) this.e).get(arkVar);
        if (avyVar2 != null) {
            pl1Var.g(arkVar, avyVar2);
        }
    }

    public cu b() {
        e28 e28Var = (e28) this.d;
        pk5 pk5Var = e28Var.c;
        p28 p28Var = (p28) this.c;
        return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) e28Var.i1.get(), (u8h) p28Var.p4.get());
    }

    public iu c() {
        e28 e28Var = (e28) this.d;
        pk5 pk5Var = e28Var.c;
        mk1 mk1Var = (mk1) e28Var.i1.get();
        cu cuVarB = b();
        w9t w9tVarQ = e28Var.q();
        w120 w120VarN = N();
        p28 p28Var = (p28) this.c;
        return gzs.b(pk5Var, mk1Var, cuVarB, w9tVarQ, w120VarN, (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(ilq ilqVar, yk6 yk6Var) {
        anq anqVar;
        lb10 w3lVar;
        if (yk6Var instanceof anq) {
            anqVar = (anq) yk6Var;
            int i = anqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                anqVar.k = i - Level.ALL_INT;
            } else {
                anqVar = new anq(this, yk6Var);
            }
        } else {
            anqVar = new anq(this, yk6Var);
        }
        Object objO = anqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anqVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            ycd ycdVar = (ycd) ((v2y) this.g).getValue();
            anqVar.h = ilqVar;
            anqVar.k = 1;
            objO = cn3.O(ycdVar, anqVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ilqVar = anqVar.h;
            hzg.W(objO);
        }
        vie vieVar = (vie) objO;
        n3l n3lVar = vieVar != null ? new n3l(((ov3) ((v2y) this.f).getValue()).a(vieVar, ilqVar.g)) : null;
        if (((Boolean) ((v2y) this.h).getValue()).booleanValue()) {
            if (n3lVar != null) {
                w3lVar = new xih(n3l.i(n3lVar.a));
            } else {
                w3lVar = null;
            }
        } else if (n3lVar != null) {
            w3lVar = new w3l(n3l.j(n3lVar.a));
        } else {
            w3lVar = null;
        }
        String strJ = w3lVar != null ? J(w3lVar.getValue()) : null;
        return strJ == null ? "" : strJ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(ilq ilqVar, yk6 yk6Var) {
        bnq bnqVar;
        n3l n3lVar;
        if (yk6Var instanceof bnq) {
            bnqVar = (bnq) yk6Var;
            int i = bnqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                bnqVar.k = i - Level.ALL_INT;
            } else {
                bnqVar = new bnq(this, yk6Var);
            }
        } else {
            bnqVar = new bnq(this, yk6Var);
        }
        Object objO = bnqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bnqVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            ycd ycdVar = (ycd) ((v2y) this.g).getValue();
            bnqVar.h = ilqVar;
            bnqVar.k = 1;
            objO = cn3.O(ycdVar, bnqVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ilqVar = bnqVar.h;
            hzg.W(objO);
        }
        vie vieVar = (vie) objO;
        double d = 0.0d;
        if (vieVar != null && (n3lVar = ilqVar.g.d) != null) {
            double d2 = n3lVar.a;
            n3l n3lVar2 = vieVar.d;
            d = d2 - (n3lVar2 != null ? n3lVar2.a : 0.0d);
        }
        return J(d);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0125 A[LOOP:0: B:33:0x011f->B:35:0x0125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object f(ilq ilqVar, ArrayList arrayList, yk6 yk6Var) {
        cnq cnqVar;
        List list;
        Object objD;
        qnq[] qnqVarArr;
        qnq[] qnqVarArr2;
        int i;
        ilq ilqVar2;
        int i2;
        List list2;
        qnq[] qnqVarArr3;
        String str;
        qnq[] qnqVarArr4;
        ArrayList arrayList2;
        Iterator it;
        ilq ilqVar3 = ilqVar;
        if (yk6Var instanceof cnq) {
            cnqVar = (cnq) yk6Var;
            int i3 = cnqVar.p;
            if ((i3 & Level.ALL_INT) != 0) {
                cnqVar.p = i3 - Level.ALL_INT;
            } else {
                cnqVar = new cnq(this, yk6Var);
            }
        } else {
            cnqVar = new cnq(this, yk6Var);
        }
        Object obj = cnqVar.n;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i4 = cnqVar.p;
        if (i4 == 0) {
            hzg.W(obj);
            qnq[] qnqVarArr5 = new qnq[6];
            apy apyVarF = dpy.f(ilqVar3.b);
            String str2 = ilqVar3.e;
            if (str2 == null) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            apy apyVar = new apy(str2);
            String str3 = ilqVar3.f;
            qnqVarArr5[0] = new knq(apyVarF, apyVar, str3 != null ? new apy(str3) : null, ((s0o) this.c).isConnected());
            cnqVar.h = ilqVar3;
            list = arrayList;
            cnqVar.i = list;
            cnqVar.j = qnqVarArr5;
            cnqVar.k = qnqVarArr5;
            cnqVar.m = 1;
            cnqVar.p = 1;
            objD = d(ilqVar3, cnqVar);
            if (objD != obj2) {
                qnqVarArr = qnqVarArr5;
                qnqVarArr2 = qnqVarArr;
                i = 1;
            }
            return obj2;
        }
        if (i4 == 1) {
            int i5 = cnqVar.m;
            qnq[] qnqVarArr6 = (qnq[]) cnqVar.k;
            qnq[] qnqVarArr7 = (qnq[]) cnqVar.j;
            List list3 = cnqVar.i;
            ilq ilqVar4 = cnqVar.h;
            hzg.W(obj);
            i = i5;
            ilqVar3 = ilqVar4;
            qnqVarArr2 = qnqVarArr7;
            objD = obj;
            qnqVarArr = qnqVarArr6;
            list = list3;
        } else {
            if (i4 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = cnqVar.m;
            str = cnqVar.l;
            qnqVarArr3 = (qnq[]) cnqVar.k;
            qnqVarArr4 = (qnq[]) cnqVar.j;
            list2 = cnqVar.i;
            ilqVar2 = cnqVar.h;
            hzg.W(obj);
        }
        qnqVarArr3[i2] = new onq(str, (String) obj, false, ((Boolean) ((v2y) this.h).getValue()).booleanValue());
        qnqVarArr4[2] = new inq(ilqVar2.a, ilqVar2.d, ilqVar2.c, false);
        qnqVarArr4[3] = new mnq(ilqVar2.a, ilqVar2.j);
        List list4 = ilqVar2.m;
        arrayList2 = new ArrayList(jz4.q(10, list4));
        it = list4.iterator();
        while (it.hasNext()) {
            arrayList2.add(mri.Z((wzs) it.next()));
        }
        qnqVarArr4[4] = new nnq(arrayList2);
        qnqVarArr4[5] = new pnq(list2, false, true);
        return isg.H(qnqVarArr4);
        String str4 = (String) objD;
        cnqVar.h = ilqVar3;
        cnqVar.i = list;
        cnqVar.j = qnqVarArr2;
        cnqVar.k = qnqVarArr;
        cnqVar.l = str4;
        cnqVar.m = i;
        cnqVar.p = 2;
        Object objE = e(ilqVar3, cnqVar);
        if (objE != obj2) {
            ilqVar2 = ilqVar3;
            i2 = i;
            obj = objE;
            qnq[] qnqVarArr8 = qnqVarArr;
            list2 = list;
            qnqVarArr3 = qnqVarArr8;
            str = str4;
            qnqVarArr4 = qnqVarArr2;
            qnqVarArr3[i2] = new onq(str, (String) obj, false, ((Boolean) ((v2y) this.h).getValue()).booleanValue());
            qnqVarArr4[2] = new inq(ilqVar2.a, ilqVar2.d, ilqVar2.c, false);
            qnqVarArr4[3] = new mnq(ilqVar2.a, ilqVar2.j);
            List list5 = ilqVar2.m;
            arrayList2 = new ArrayList(jz4.q(10, list5));
            it = list5.iterator();
            while (it.hasNext()) {
                arrayList2.add(mri.Z((wzs) it.next()));
            }
            qnqVarArr4[4] = new nnq(arrayList2);
            qnqVarArr4[5] = new pnq(list2, false, true);
            return isg.H(qnqVarArr4);
        }
        return obj2;
    }

    public gqv g() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.f;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        aqv aqvVarD = aqv.d((j3l) this.e, size);
        byte b = 1;
        aqvVarD.b.a = 1;
        ffg ffgVar = new ffg(surface);
        this.c = ffgVar;
        lpi lpiVarU = k4q.U(ffgVar.e);
        anc ancVar = new anc((Object) surface, (Object) surfaceTexture, (byte) 27);
        lpiVarU.k(new b6e(lpiVarU, ancVar, (byte) 0), pg9.b());
        aqvVarD.b((ffg) this.c, cx9.d, -1);
        bqv bqvVar = (bqv) this.h;
        if (bqvVar != null) {
            bqvVar.b();
        }
        bqv bqvVar2 = new bqv(new zag(this, b));
        this.h = bqvVar2;
        aqvVarD.f = bqvVar2;
        return aqvVarD.c();
    }

    public su3 i(String str) {
        return (su3) ((HashMap) this.c).get(str);
    }

    @Override // defpackage.lo50
    public lpi j(ne20 ne20Var, ko50 ko50Var) {
        synchronized (this) {
            cv40 cv40VarI = ko50Var.i((jo50) ne20Var.d);
            co50 co50Var = new co50((String) this.f);
            switch (cv40VarI.a) {
                case 0:
                    cv40VarI.d = co50Var;
                    break;
                default:
                    cv40VarI.d = co50Var;
                    break;
            }
            l050 l050Var = (l050) cv40VarI.c();
            l050Var.f();
            l050Var.f();
            zzm zzmVar = l050Var.f().d;
            if (zzmVar.t != null || zzmVar.y != null) {
                this.g = l050Var;
                return ((g620) this.c).x(ne20Var, ko50Var, l050Var);
            }
            dq50 dq50VarF = l050Var.f();
            return ha50.h(a660.r(((tnt) this.d).z(ne20Var, ko50Var, l050Var)), new hh50(this, ne20Var, new bo50(ko50Var, ne20Var, dq50VarF.d, dq50VarF.f, (Executor) this.h, dq50VarF.j, null), ko50Var, l050Var, (byte) 1), (Executor) this.h);
        }
    }

    @Override // defpackage.lo50
    public Object k() {
        l050 l050Var;
        synchronized (this) {
            l050Var = (l050) this.g;
        }
        return l050Var;
    }

    public su3 l(String str) {
        HashMap map = (HashMap) this.c;
        su3 su3Var = (su3) map.get(str);
        if (su3Var != null) {
            return su3Var;
        }
        SparseArray sparseArray = (SparseArray) this.d;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        su3 su3Var2 = new su3(iKeyAt, str, xl8.c);
        map.put(str, su3Var2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.f).put(iKeyAt, true);
        ((tu3) this.g).b(su3Var2);
        return su3Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(long j, yk6 yk6Var) {
        qb00 qb00Var;
        if (yk6Var instanceof qb00) {
            qb00Var = (qb00) yk6Var;
            int i = qb00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                qb00Var.j = i - Level.ALL_INT;
            } else {
                qb00Var = new qb00(this, yk6Var);
            }
        } else {
            qb00Var = new qb00(this, yk6Var);
        }
        Object objO = qb00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qb00Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            vf3 vf3VarF0 = ((sfk) this.h).f0(j);
            qb00Var.j = 1;
            objO = p45.o(vf3VarF0, k6l.FIRST_OR_DEFAULT, qb00Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        b40 b40Var = (b40) objO;
        if (b40Var != null) {
            long trailId = b40Var.getTrailId();
            if (trailId > 0) {
                return Long.valueOf(trailId);
            }
        }
        return null;
    }

    public void n(long j) {
        tu3 tu3Var;
        SparseArray sparseArray = (SparseArray) this.d;
        HashMap map = (HashMap) this.c;
        tu3 tu3Var2 = (tu3) this.g;
        tu3Var2.e(j);
        tu3 tu3Var3 = (tu3) this.h;
        if (tu3Var3 != null) {
            tu3Var3.e(j);
        }
        if (tu3Var2.c() || (tu3Var = (tu3) this.h) == null || !tu3Var.c()) {
            tu3Var2.h(map, sparseArray);
        } else {
            ((tu3) this.h).h(map, sparseArray);
            tu3Var2.f(map);
        }
        tu3 tu3Var4 = (tu3) this.h;
        if (tu3Var4 != null) {
            tu3Var4.delete();
            this.h = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec A[PHI: r1 r7
  0x00ec: PHI (r1v20 java.lang.Object) = (r1v19 java.lang.Object), (r1v1 java.lang.Object) binds: [B:40:0x00e8, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r7v10 vie) = (r7v7 vie), (r7v11 vie) binds: [B:40:0x00e8, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x0108 A[PHI: r1 r11
  0x0108: PHI (r1v25 java.lang.Object) = (r1v24 java.lang.Object), (r1v1 java.lang.Object) binds: [B:45:0x0104, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0108: PHI (r11v12 long) = (r11v11 long), (r11v13 long) binds: [B:45:0x0104, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0159  */
    /* JADX WARN: Code duplicated, block: B:63:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cb  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        if (r1 == r6) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0180, code lost:
    
        if (r1 == r6) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(defpackage.yk6 r24) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.o(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (A(r7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.go9
            if (r0 == 0) goto L13
            r0 = r9
            go9 r0 = (defpackage.go9) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            go9 r0 = new go9
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2d
            defpackage.hzg.W(r9)
            goto L64
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L34:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L59
        L3a:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L4e
        L40:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.k = r5
            java.lang.Object r9 = r6.y(r7, r0)
            if (r9 != r1) goto L4e
            goto L63
        L4e:
            r0.h = r7
            r0.k = r4
            java.lang.Object r9 = r6.z(r7, r0)
            if (r9 != r1) goto L59
            goto L63
        L59:
            r0.h = r7
            r0.k = r3
            java.lang.Object r6 = r6.A(r7, r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.p(long, yk6):java.lang.Object");
    }

    public ycd q() {
        qty qtyVar = (qty) ((ya30) this.c);
        qtyVar.getClass();
        return p45.G(new nfd(p45.G(new cgu(new moq(qtyVar, null, (byte) 19)), (io6) this.g), ((cmw) ((slw) this.f)).b(), new yoe(this, null)), (io6) this.h);
    }

    public void s(iy5 iy5Var, long j, Long l) {
        ah0 ah0Var;
        hz0 hz0Var = (hz0) this.g;
        int i = dq2.a[iy5Var.ordinal()];
        if (i == 1) {
            ah0Var = ah0.Garmin;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            ah0Var = ah0.Coros;
        }
        hz0Var.b(new oqy(ah0Var, Long.valueOf(j), Boolean.FALSE, l));
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 5:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA = xfg.a(16);
                e28 e28Var = (e28) this.d;
                pl1VarA.g(g5q.class, e28Var.H);
                pl1VarA.g(ihs.class, e28Var.K);
                pl1VarA.g(iet.class, e28Var.L);
                pl1VarA.g(mgt.class, e28Var.M);
                pl1VarA.g(art.class, e28Var.N);
                pl1VarA.g(net.class, e28Var.P);
                pl1VarA.g(xcp.class, e28Var.Q);
                pl1VarA.g(b9y.class, e28Var.W);
                pl1VarA.g(btu.class, e28Var.X);
                pl1VarA.g(imi.class, (z38) this.f);
                pl1VarA.g(usf.class, e28Var.I1);
                pl1VarA.g(osu.class, e28Var.K1);
                pl1VarA.g(epu.class, e28Var.L1);
                pl1VarA.g(dms.class, e28Var.N1);
                pl1VarA.g(fs6.class, e28Var.O1);
                pl1VarA.g(bju.class, (z38) this.g);
                saveToListBottomSheetFragment.s = new el20(pl1VarA.d(true));
                p28 p28Var = (p28) this.c;
                p28Var.o2();
                saveToListBottomSheetFragment.v = c();
                saveToListBottomSheetFragment.w = (tfj) p28Var.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) ((dor) this.h).get();
                break;
            default:
                MapDisplayFragment mapDisplayFragment = (MapDisplayFragment) obj;
                y08 y08Var = (y08) this.d;
                a.a(mapDisplayFragment, y08Var.e());
                mapDisplayFragment.viewModelFactory = y08Var.Q();
                p28 p28Var2 = (p28) this.c;
                mapDisplayFragment.telemetry = (ofy) p28Var2.c3.get();
                mapDisplayFragment.overlayFactory = new kho((nx7) ((dor) this.e).get(), (ox7) ((dor) this.f).get(), (px7) ((dor) this.g).get(), (g48) this.h, p28Var2.e(), p28Var2.q1(), (ofy) p28Var2.c3.get(), (gmf) p28Var2.s9.get());
                mapDisplayFragment.mapSelectionSource = (xak) p28Var2.la.get();
                mapDisplayFragment.showMapOptionsBottomSheetDialog = (l) p28Var2.qa.get();
                mapDisplayFragment.showUpsellLazy = il9.a(p28Var2.S8);
                mapDisplayFragment.applyMapCameraBounds = new kr1((ofy) p28Var2.c3.get(), new ov3(), new lr1((ofy) p28Var2.c3.get()));
                mapDisplayFragment.applyMapFlyToAnimation = new lr1((ofy) p28Var2.c3.get());
                mapDisplayFragment.getClickableFeaturesUseCase = new vme();
                mapDisplayFragment.getTappedRouteSegmentIndexUseCase = new zwe();
                mapDisplayFragment.cancelInFlightLongPressPanUseCase = new n64();
                mapDisplayFragment.mapViewBoundInsetsFlow = (iek) y08Var.g3.get();
                mapDisplayFragment.ioDispatcher = (io6) p28Var2.M2.get();
                mapDisplayFragment.mainDispatcher = (io6) p28Var2.x8.get();
                mapDisplayFragment.nonNorthOrientedBoundsChange = cn1.c(0, 0, null, 7);
                mapDisplayFragment.systemTimeProvider = (g4y) p28Var2.I3.get();
                mapDisplayFragment.debugZoomLevelEnabledFlowUseCase = p28Var2.E();
                mapDisplayFragment.overlaySelectedTimeProvider = (cko) p28Var2.Rb.get();
                mapDisplayFragment.heatmapFilterProvider = (gmf) p28Var2.s9.get();
                mapDisplayFragment.mapCameraStatePreferenceDelegate = new nrj((ozq) p28Var2.u3.get(), (ofy) p28Var2.c3.get());
                mapDisplayFragment.mapLayerMenuExtrasRepository = y08Var.B();
                mapDisplayFragment.setMapContentProvider$ui((itj) y08Var.d2.get());
                break;
        }
    }

    public void u(String str) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f;
        HashMap map = (HashMap) this.c;
        su3 su3Var = (su3) map.get(str);
        if (su3Var != null && su3Var.c.isEmpty() && su3Var.d.isEmpty()) {
            map.remove(str);
            int i = su3Var.a;
            boolean z = sparseBooleanArray.get(i);
            ((tu3) this.g).g(su3Var, z);
            SparseArray sparseArray = (SparseArray) this.d;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.e).put(i, true);
            }
        }
    }

    public void v(String str) {
        str.getClass();
        b55 b55Var = (b55) ((lnc) this.c);
        b55Var.getClass();
        y.a("CommunityActivityNavigator", "Navigating to single post at ".concat(str));
        z13 z13Var = b55Var.a;
        int i = SingleCommunityFeedPostActivity.s;
        z13Var.getClass();
        Intent intent = new Intent(z13Var, (Class<?>) SingleCommunityFeedPostActivity.class);
        intent.putExtra("post_url", str);
        z13Var.startActivity(intent);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object w(vkl vklVar, yk6 yk6Var) {
        hk4 hk4Var;
        if (yk6Var instanceof hk4) {
            hk4Var = (hk4) yk6Var;
            int i = hk4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                hk4Var.k = i - Level.ALL_INT;
            } else {
                hk4Var = new hk4(this, yk6Var);
            }
        } else {
            hk4Var = new hk4(this, yk6Var);
        }
        hk4 hk4Var2 = hk4Var;
        Object objQ = hk4Var2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hk4Var2.k;
        if (i2 == 0) {
            hzg.W(objQ);
            ((duy) ((g4y) this.f)).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            vu9 vu9Var = wu9.c;
            long jF = jCurrentTimeMillis - wu9.f(bb20.G0(1, cv9.DAYS));
            ov9 ov9Var = (ov9) this.c;
            long j = vklVar.b;
            hk4Var2.h = vklVar;
            hk4Var2.k = 1;
            objQ = ov9Var.Q(j, jF, hk4Var2);
            if (objQ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vklVar = hk4Var2.h;
            hzg.W(objQ);
        }
        if (((Number) objQ).intValue() == 0) {
            return vklVar;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(String str, String str2, yk6 yk6Var) {
        ho9 ho9Var;
        if (yk6Var instanceof ho9) {
            ho9Var = (ho9) yk6Var;
            int i = ho9Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ho9Var.j = i - Level.ALL_INT;
            } else {
                ho9Var = new ho9(this, yk6Var);
            }
        } else {
            ho9Var = new ho9(this, yk6Var);
        }
        Object obj = ho9Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ho9Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            u1s u1sVar = (u1s) this.c;
            pcg pcgVar = new pcg((Context) this.f);
            pcgVar.c = str;
            pcgVar.g = str2;
            pcgVar.o = eu3.WRITE_ONLY;
            rcg rcgVarA = pcgVar.a();
            ho9Var.j = 1;
            if (u1sVar.b(rcgVarA, ho9Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        if (x(r1, r4, r2) == r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(long r22, defpackage.yk6 r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r24
            boolean r2 = r1 instanceof defpackage.io9
            if (r2 == 0) goto L17
            r2 = r1
            io9 r2 = (defpackage.io9) r2
            int r3 = r2.m
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.m = r3
            goto L1c
        L17:
            io9 r2 = new io9
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.k
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.m
            r5 = 0
            meg r6 = defpackage.meg.b
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L42
            if (r4 == r8) goto L38
            if (r4 != r7) goto L32
            defpackage.hzg.W(r1)
            goto La6
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r5
        L38:
            long r9 = r2.h
            java.lang.String r4 = r2.j
            k92 r11 = r2.i
            defpackage.hzg.W(r1)
            goto L8e
        L42:
            defpackage.hzg.W(r1)
            java.lang.Object r1 = r0.d
            jp8 r1 = (defpackage.jp8) r1
            y50 r1 = r1.a()
            y50 r4 = defpackage.y50.Satellite
            if (r1 != r4) goto L55
            neg r1 = defpackage.neg.b
            r13 = r1
            goto L56
        L55:
            r13 = r6
        L56:
            ri1 r1 = defpackage.ri1.a
            java.lang.Object r4 = r0.f
            android.content.Context r4 = (android.content.Context) r4
            r1.getClass()
            java.lang.String r14 = defpackage.ri1.a(r4)
            r9 = r14
            r14 = 1
            r15 = 4
            r12 = 0
            r10 = r22
            java.lang.String r1 = defpackage.oie.w(r9, r10, r12, r13, r14, r15)
            r19 = 0
            r20 = 28
            r17 = 0
            r18 = 0
            r15 = r22
            r14 = r9
            java.lang.String r4 = defpackage.oie.w(r14, r15, r17, r18, r19, r20)
            r2.i = r13
            r2.j = r9
            r2.h = r10
            r2.m = r8
            java.lang.Object r1 = r0.x(r1, r4, r2)
            if (r1 != r3) goto L8b
            goto La5
        L8b:
            r4 = r9
            r9 = r10
            r11 = r13
        L8e:
            java.lang.String r1 = defpackage.b0f.l(r4, r9, r11, r8)
            r8 = 0
            java.lang.String r4 = defpackage.b0f.l(r4, r9, r6, r8)
            r2.i = r5
            r2.j = r5
            r2.h = r9
            r2.m = r7
            java.lang.Object r0 = r0.x(r1, r4, r2)
            if (r0 != r3) goto La6
        La5:
            return r3
        La6:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.y(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f7, code lost:
    
        if (r6.g(r7, r0, r11) == r5) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object z(long r30, defpackage.yk6 r32) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3l.z(long, yk6):java.lang.Object");
    }

    public /* synthetic */ k3l(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = serializable;
        this.h = obj5;
    }

    public k3l(Context context, String str, nz3 nz3Var, gc50 gc50Var) {
        this.b = (byte) 19;
        this.h = new oi40();
        this.d = context;
        this.e = str;
        this.f = nz3Var;
        this.g = gc50Var;
    }

    public k3l(tg40 tg40Var) {
        this.b = (byte) 22;
        this.c = tg40Var;
        m160 m160Var = o160.c;
        this.d = g260.f;
        this.e = l260.h;
    }

    public k3l(lnc lncVar, NotificationsInboxFragment notificationsInboxFragment, NotificationsInboxFragment notificationsInboxFragment2, nu5 nu5Var, NotificationsInboxFragment notificationsInboxFragment3, mu5 mu5Var) {
        this.b = (byte) 12;
        lncVar.getClass();
        notificationsInboxFragment.getClass();
        notificationsInboxFragment2.getClass();
        nu5Var.getClass();
        notificationsInboxFragment3.getClass();
        mu5Var.getClass();
        this.c = lncVar;
        this.d = notificationsInboxFragment;
        this.e = notificationsInboxFragment2;
        this.f = nu5Var;
        this.g = notificationsInboxFragment3;
        this.h = mu5Var;
    }

    public k3l(Context context, jv1 jv1Var, ft4 ft4Var, l8i l8iVar, b06 b06Var, x16 x16Var) {
        this.b = (byte) 4;
        b06Var.getClass();
        x16Var.getClass();
        this.c = context;
        this.d = jv1Var;
        this.e = ft4Var;
        this.f = l8iVar;
        this.g = b06Var;
        this.h = x16Var;
    }

    public k3l(iee ieeVar, wde wdeVar, fo6 fo6Var, ao6 ao6Var, hz0 hz0Var, tfj tfjVar) {
        this.b = (byte) 1;
        wdeVar.getClass();
        ao6Var.getClass();
        hz0Var.getClass();
        tfjVar.getClass();
        this.c = ieeVar;
        this.d = wdeVar;
        this.e = fo6Var;
        this.f = ao6Var;
        this.g = hz0Var;
        this.h = tfjVar;
    }

    public k3l(gvi gviVar, j4d j4dVar, yti ytiVar, ofy ofyVar, to6 to6Var) {
        this.b = (byte) 10;
        gviVar.getClass();
        j4dVar.getClass();
        ytiVar.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        this.c = gviVar;
        this.d = j4dVar;
        this.e = ytiVar;
        this.f = ofyVar;
        this.g = to6Var;
        this.h = myh.b(new rog(this, (byte) 21));
    }

    public k3l(ov9 ov9Var, anc ancVar, ofy ofyVar, g4y g4yVar, l9y l9yVar, io6 io6Var) {
        this.b = (byte) 3;
        ofyVar.getClass();
        g4yVar.getClass();
        io6Var.getClass();
        this.c = ov9Var;
        this.d = ancVar;
        this.e = ofyVar;
        this.f = g4yVar;
        this.g = l9yVar;
        this.h = io6Var;
    }

    public k3l(dc8 dc8Var, spv spvVar, yza yzaVar, n030 n030Var, f2w f2wVar, io6 io6Var) {
        this.b = (byte) 15;
        dc8Var.getClass();
        spvVar.getClass();
        yzaVar.getClass();
        io6Var.getClass();
        this.c = dc8Var;
        this.d = spvVar;
        this.e = yzaVar;
        this.f = n030Var;
        this.g = f2wVar;
        this.h = io6Var;
    }

    public k3l(io6 io6Var, io6 io6Var2, j1o j1oVar, nu50 nu50Var, aty atyVar) {
        this.b = (byte) 11;
        io6Var.getClass();
        io6Var2.getClass();
        atyVar.getClass();
        this.c = io6Var;
        this.d = io6Var2;
        this.e = j1oVar;
        this.f = nu50Var;
        this.g = atyVar;
        this.h = myh.b(new v5j((byte) 28));
    }

    public k3l(dsn dsnVar, mq50 mq50Var, ofy ofyVar) {
        this.b = (byte) 17;
        dsnVar.getClass();
        ofyVar.getClass();
        this.c = dsnVar;
        this.d = mq50Var;
        this.e = ofyVar;
        e6x e6xVarO = al6.O(eqx.a);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
    }

    public k3l(s0o s0oVar, n030 n030Var, faj fajVar) {
        this.b = (byte) 14;
        s0oVar.getClass();
        fajVar.getClass();
        this.c = s0oVar;
        this.d = n030Var;
        this.e = fajVar;
        this.f = myh.b(new ryp((byte) 12));
        final byte b = 0;
        this.g = myh.b(new Function0(this) { // from class: zmq
            public final /* synthetic */ k3l c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                k3l k3lVar = this.c;
                switch (b2) {
                    case 0:
                        return new b6m(c0s.a(((faj) k3lVar.e).b("PoiPageDetailMapper")), (byte) 1);
                    default:
                        return Boolean.valueOf(((n030) k3lVar.d).k() == vok.Metric);
                }
            }
        });
        final byte b2 = 1;
        this.h = myh.b(new Function0(this) { // from class: zmq
            public final /* synthetic */ k3l c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                k3l k3lVar = this.c;
                switch (b3) {
                    case 0:
                        return new b6m(c0s.a(((faj) k3lVar.e).b("PoiPageDetailMapper")), (byte) 1);
                    default:
                        return Boolean.valueOf(((n030) k3lVar.d).k() == vok.Metric);
                }
            }
        });
    }

    public k3l(u1s u1sVar, jp8 jp8Var, ze00 ze00Var, Context context, ho3 ho3Var, nt3 nt3Var) {
        this.b = (byte) 8;
        u1sVar.getClass();
        ze00Var.getClass();
        this.c = u1sVar;
        this.d = jp8Var;
        this.e = ze00Var;
        this.f = context;
        this.g = ho3Var;
        this.h = nt3Var;
    }

    public k3l(ya30 ya30Var, zfk zfkVar, ti00 ti00Var, slw slwVar, io6 io6Var, io6 io6Var2, q0b q0bVar) {
        this.b = (byte) 9;
        ya30Var.getClass();
        ti00Var.getClass();
        slwVar.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        this.c = ya30Var;
        this.d = zfkVar;
        this.e = ti00Var;
        this.f = slwVar;
        this.g = io6Var;
        this.h = io6Var2;
    }

    public k3l(s9 s9Var, io6 io6Var, o220 o220Var, k3l k3lVar, ofy ofyVar, sfk sfkVar) {
        this.b = (byte) 18;
        s9Var.getClass();
        io6Var.getClass();
        o220Var.getClass();
        ofyVar.getClass();
        sfkVar.getClass();
        this.c = s9Var;
        this.d = io6Var;
        this.e = o220Var;
        this.f = k3lVar;
        this.g = ofyVar;
        this.h = sfkVar;
    }

    public k3l(g620 g620Var, tnt tntVar, ir50 ir50Var, String str, pp40 pp40Var) {
        this.b = (byte) 21;
        this.c = g620Var;
        this.d = tntVar;
        this.e = ir50Var;
        this.f = str;
        this.h = pp40Var;
    }

    public k3l(phm phmVar, ga6 ga6Var, ofy ofyVar, dgn dgnVar, ybp ybpVar, hz0 hz0Var) {
        this.b = HttpConstants.CR;
        ofyVar.getClass();
        ybpVar.getClass();
        hz0Var.getClass();
        this.c = phmVar;
        this.d = ga6Var;
        this.e = ofyVar;
        this.f = dgnVar;
        this.g = ybpVar;
        this.h = hz0Var;
    }

    public k3l(z1x z1xVar, File file) {
        this.b = (byte) 2;
        this.c = new HashMap();
        this.d = new SparseArray();
        this.e = new SparseBooleanArray();
        this.f = new SparseBooleanArray();
        n640 n640Var = new n640(z1xVar);
        File file2 = new File(file, "cached_content_index.exi");
        lp3 lp3Var = new lp3();
        lp3Var.c = null;
        lp3Var.d = null;
        lp3Var.e = new tb60(file2);
        this.g = n640Var;
        this.h = lp3Var;
    }

    public k3l(suy suyVar) {
        this.b = (byte) 7;
        this.c = suyVar;
        ofg ofgVar = sfg.c;
        this.d = cqs.f;
        this.e = hqs.h;
    }

    public k3l(p28 p28Var, y08 y08Var, c56 c56Var) {
        this.b = (byte) 6;
        this.c = p28Var;
        this.d = y08Var;
        byte b = 0;
        this.e = gdw.a(new g48(p28Var, this, 0, b));
        this.f = gdw.a(new g48(p28Var, this, 1, b));
        this.g = gdw.a(new g48(p28Var, this, 2, b));
        this.h = new g48(p28Var, this, 3, b);
    }

    public k3l(p28 p28Var, e28 e28Var) {
        this.b = (byte) 5;
        this.c = p28Var;
        this.d = e28Var;
        this.e = new z38(p28Var, e28Var, this, 1, (byte) 2);
        byte b = 2;
        this.f = new z38(p28Var, e28Var, this, 0, b);
        this.g = new z38(p28Var, e28Var, this, 2, b);
        this.h = gdw.a(new z38(p28Var, e28Var, this, 3, b));
    }
}
