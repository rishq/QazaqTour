package defpackage;

import android.animation.AnimatorSet;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.CurrentAccessTokenExpirationBroadcastReceiver;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.threading.AnimationThreadController;
import io.ktor.http.LinkHeader;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g7 implements lo20, l2p, xvh {
    public static g7 h;
    public static g7 j;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public static final jy9 g = new jy9(22);
    public static final Object i = new Object();

    public g7(vf1 vf1Var, ioy ioyVar, List list, j39 j39Var, fqd fqdVar) {
        int i2;
        vf1 vf1Var2 = vf1Var;
        ioy ioyVar2 = ioyVar;
        this.b = vf1Var2;
        this.c = list;
        f2i f2iVar = f2i.NONE;
        final byte b = 0;
        this.d = myh.a(f2iVar, new Function0(this) { // from class: uel
            public final /* synthetic */ g7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                Object obj = null;
                int i3 = 1;
                g7 g7Var = this.c;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) g7Var.f;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fD = ((k2p) obj2).a.d();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i3);
                                    float fD2 = ((k2p) obj3).a.d();
                                    if (Float.compare(fD, fD2) < 0) {
                                        obj2 = obj3;
                                        fD = fD2;
                                    }
                                    if (i3 != size) {
                                        i3++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        k2p k2pVar = (k2p) obj;
                        return Float.valueOf(k2pVar != null ? k2pVar.a.d() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) g7Var.f;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fB = ((k2p) obj4).a.j.b();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i3);
                                    float fB2 = ((k2p) obj5).a.j.b();
                                    if (Float.compare(fB, fB2) < 0) {
                                        obj4 = obj5;
                                        fB = fB2;
                                    }
                                    if (i3 != size2) {
                                        i3++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        k2p k2pVar2 = (k2p) obj;
                        return Float.valueOf(k2pVar2 != null ? k2pVar2.a.j.b() : 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.e = myh.a(f2iVar, new Function0(this) { // from class: uel
            public final /* synthetic */ g7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                Object obj = null;
                int i3 = 1;
                g7 g7Var = this.c;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) g7Var.f;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fD = ((k2p) obj2).a.d();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i3);
                                    float fD2 = ((k2p) obj3).a.d();
                                    if (Float.compare(fD, fD2) < 0) {
                                        obj2 = obj3;
                                        fD = fD2;
                                    }
                                    if (i3 != size) {
                                        i3++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        k2p k2pVar = (k2p) obj;
                        return Float.valueOf(k2pVar != null ? k2pVar.a.d() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) g7Var.f;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fB = ((k2p) obj4).a.j.b();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i3);
                                    float fB2 = ((k2p) obj5).a.j.b();
                                    if (Float.compare(fB, fB2) < 0) {
                                        obj4 = obj5;
                                        fB = fB2;
                                    }
                                    if (i3 != size2) {
                                        i3++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        k2p k2pVar2 = (k2p) obj;
                        return Float.valueOf(k2pVar2 != null ? k2pVar2.a.j.b() : 0.0f);
                }
            }
        });
        n2p n2pVar = ioyVar2.b;
        vf1 vf1Var3 = wf1.a;
        ArrayList arrayList = vf1Var2.e;
        String str = vf1Var2.c;
        List listB0 = (arrayList == null || (listB0 = CollectionsKt.B0(arrayList, new gp6((byte) 15))) == null) ? y9a.b : listB0;
        ArrayList arrayList2 = new ArrayList();
        x42 x42Var = new x42();
        int size = listB0.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            uf1 uf1Var = (uf1) listB0.get(i3);
            uf1 uf1VarA = uf1.a(uf1Var, n2pVar.a((n2p) uf1Var.a), b, 14);
            Object obj = uf1VarA.a;
            int i5 = uf1VarA.c;
            int i6 = uf1VarA.b;
            while (i4 < i6 && !x42Var.isEmpty()) {
                uf1 uf1Var2 = (uf1) x42Var.last();
                int i7 = uf1Var2.c;
                listB0 = listB0;
                Object obj2 = uf1Var2.a;
                if (i6 < i7) {
                    arrayList2.add(new uf1(i4, i6, obj2));
                    i4 = i6;
                } else {
                    int i8 = size;
                    arrayList2.add(new uf1(i4, i7, obj2));
                    i4 = uf1Var2.c;
                    while (!x42Var.isEmpty() && i4 == ((uf1) x42Var.last()).c) {
                        x42Var.removeLast();
                    }
                    size = i8;
                }
            }
            List list2 = listB0;
            int i9 = size;
            if (i4 < i6) {
                arrayList2.add(new uf1(i4, i6, n2pVar));
                i4 = i6;
            }
            uf1 uf1Var3 = (uf1) x42Var.q();
            if (uf1Var3 != null) {
                int i10 = uf1Var3.c;
                Object obj3 = uf1Var3.a;
                int i11 = uf1Var3.b;
                if (i11 == i6 && i10 == i5) {
                    x42Var.removeLast();
                    x42Var.addLast(new uf1(i6, i5, ((n2p) obj3).a((n2p) obj)));
                } else if (i11 == i10) {
                    arrayList2.add(new uf1(i11, i10, obj3));
                    x42Var.removeLast();
                    x42Var.addLast(new uf1(i6, i5, obj));
                } else {
                    if (i10 < i5) {
                        qfu.e();
                        throw null;
                    }
                    x42Var.addLast(new uf1(i6, i5, ((n2p) obj3).a((n2p) obj)));
                }
            } else {
                x42Var.addLast(new uf1(i6, i5, obj));
            }
            i3++;
            listB0 = list2;
            size = i9;
            b = 0;
        }
        while (i4 <= str.length() && !x42Var.isEmpty()) {
            uf1 uf1Var4 = (uf1) x42Var.last();
            Object obj4 = uf1Var4.a;
            int i12 = uf1Var4.c;
            arrayList2.add(new uf1(i4, i12, obj4));
            while (!x42Var.isEmpty() && i12 == ((uf1) x42Var.last()).c) {
                x42Var.removeLast();
            }
            i4 = i12;
        }
        if (i4 < str.length()) {
            arrayList2.add(new uf1(i4, str.length(), n2pVar));
        }
        if (arrayList2.isEmpty()) {
            i2 = 0;
            arrayList2.add(new uf1(0, 0, n2pVar));
        } else {
            i2 = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i13 = i2;
        while (i13 < size2) {
            uf1 uf1Var5 = (uf1) arrayList2.get(i13);
            int i14 = uf1Var5.b;
            int i15 = uf1Var5.c;
            String strSubstring = i14 != i15 ? str.substring(i14, i15) : "";
            List listA = wf1.a(vf1Var2, i14, i15, new ij((byte) 2));
            vf1 vf1Var4 = new vf1(strSubstring, listA == null ? y9a.b : listA);
            n2p n2pVar2 = (n2p) uf1Var5.a;
            if (n2pVar2.b == 0) {
                n2pVar2 = new n2p(n2pVar2.a, n2pVar.b, n2pVar2.c, n2pVar2.d, n2pVar2.e, n2pVar2.f, n2pVar2.g, n2pVar2.h, n2pVar2.i);
            }
            ioy ioyVar3 = new ioy(ioyVar2.a, n2pVar.a(n2pVar2));
            List list3 = vf1Var4.b;
            List list4 = list3 == null ? y9a.b : list3;
            List list5 = (List) this.c;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i16 = 0;
            while (i16 < size3) {
                uf1 uf1Var6 = (uf1) list5.get(i16);
                int i17 = uf1Var6.b;
                n2p n2pVar3 = n2pVar;
                int i18 = uf1Var6.c;
                if (wf1.b(i14, i15, i17, i18)) {
                    if (i14 > i17 || i18 > i15) {
                        hmg.a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new uf1(i17 - i14, i18 - i14, uf1Var6.a));
                }
                i16++;
                list5 = list5;
                n2pVar = n2pVar3;
            }
            arrayList3.add(new k2p(new u71(strSubstring, ioyVar3, list4, arrayList4, fqdVar, j39Var), i14, i15));
            i13++;
            vf1Var2 = vf1Var;
            ioyVar2 = ioyVar;
            str = str;
            arrayList2 = arrayList2;
        }
        this.f = arrayList3;
    }

    public static g7 j(Context context) {
        g7 g7Var;
        synchronized (i) {
            try {
                g7Var = j;
                if (g7Var == null) {
                    g7Var = new g7(context.getApplicationContext());
                    j = g7Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g7Var;
    }

    @Override // defpackage.xvh
    public boolean a() {
        return ((bl20) this.f) != null;
    }

    @Override // defpackage.l2p
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((k2p) arrayList.get(i2)).a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.l2p
    public float c() {
        return ((Number) ((xvh) this.e).getValue()).floatValue();
    }

    @Override // defpackage.l2p
    public float d() {
        return ((Number) ((xvh) this.d).getValue()).floatValue();
    }

    public void e(wq3 wq3Var, Class cls) {
        ((ArrayList) this.c).add(new Pair(wq3Var, cls));
    }

    public void f(bvc bvcVar, Class cls) {
        ((ArrayList) this.e).add(new Pair(bvcVar, cls));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public Bidi g(int i2) {
        Bidi bidi;
        Layout layout = (Layout) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        boolean[] zArr = (boolean[]) this.e;
        if (zArr[i2]) {
            return (Bidi) arrayList2.get(i2);
        }
        int iIntValue = i2 == 0 ? 0 : ((Number) arrayList.get(i2 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i2)).intValue();
        int i3 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f;
        if (cArr == null || cArr.length < i3) {
            cArr = new char[i3];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i3)) {
            bidi = new Bidi(cArr2, 0, null, 0, i3, layout.getParagraphDirection(layout.getLineForOffset(l(i2))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i2, bidi);
        zArr[i2] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f = cArr2;
        return bidi;
    }

    @Override // defpackage.xvh
    public Object getValue() {
        bl20 bl20Var = (bl20) this.f;
        if (bl20Var != null) {
            return bl20Var;
        }
        bl20 bl20VarS = dbu.c((ll20) ((Function0) this.c).invoke(), (il20) ((Function0) this.d).invoke(), (hw6) ((Function0) this.e).invoke()).s((ceh) this.b);
        this.f = bl20VarS;
        return bl20VarS;
    }

    public float h(int i2, boolean z) {
        Layout layout = (Layout) this.b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i2));
        if (i2 > lineEnd) {
            i2 = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i2) : layout.getSecondaryHorizontal(i2);
    }

    public float i(int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        Layout layout = (Layout) this.b;
        if (!z2) {
            return h(i2, z);
        }
        int iC = cb60.C(layout, i2, z2);
        int lineStart = layout.getLineStart(iC);
        int lineEnd = layout.getLineEnd(iC);
        if (i2 != lineStart && i2 != lineEnd) {
            return h(i2, z);
        }
        if (i2 == 0 || i2 == layout.getText().length()) {
            return h(i2, z);
        }
        int iK = k(i2, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(l(iK))) == -1;
        int iM = m(lineEnd, lineStart);
        int iL = l(iK);
        int i5 = lineStart - iL;
        int i6 = iM - iL;
        Bidi bidiG = g(iK);
        Bidi bidiCreateLineBidi = bidiG != null ? bidiG.createLineBidi(i5, i6) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i2 == lineStart ? z3 : !z3 ? layout.getLineLeft(iC) : layout.getLineRight(iC);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        juh[] juhVarArr = new juh[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            juhVarArr[i7] = new juh(bidiCreateLineBidi.getRunStart(i7) + lineStart, bidiCreateLineBidi.getRunLimit(i7) + lineStart, bidiCreateLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) bidiCreateLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, juhVarArr, 0, runCount);
        if (i2 == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i4 = -1;
                    break;
                }
                if (juhVarArr[i9].b() == i2) {
                    i4 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == juhVarArr[i4].c()) ? !z3 : z3;
            if (i4 == 0 && z4) {
                return layout.getLineLeft(iC);
            }
            if (i4 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(juhVarArr[i4 - 1].b()) : layout.getPrimaryHorizontal(juhVarArr[i4 + 1].b());
            }
            return layout.getLineRight(iC);
        }
        int iM2 = i2 > iM ? m(i2, lineStart) : i2;
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i3 = -1;
                break;
            }
            if (juhVarArr[i10].a() == iM2) {
                i3 = i10;
                break;
            }
            i10++;
        }
        boolean z5 = (z || z3 == juhVarArr[i3].c()) ? z3 : !z3;
        if (i3 == 0 && z5) {
            return layout.getLineLeft(iC);
        }
        if (i3 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(juhVarArr[i3 - 1].a()) : layout.getPrimaryHorizontal(juhVarArr[i3 + 1].a());
        }
        return layout.getLineRight(iC);
    }

    public int k(int i2, boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        int iG = iz4.g(arrayList, Integer.valueOf(i2));
        int i3 = iG < 0 ? -(iG + 1) : iG + 1;
        if (z && i3 > 0) {
            int i4 = i3 - 1;
            if (i2 == ((Number) arrayList.get(i4)).intValue()) {
                return i4;
            }
        }
        return i3;
    }

    public int l(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.c).get(i2 - 1)).intValue();
    }

    public int m(int i2, int i3) {
        while (i2 > i3) {
            char cCharAt = ((Layout) this.b).getText().charAt(i2 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((Intrinsics.g(cCharAt, 8192) < 0 || Intrinsics.g(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i2;
            }
            i2--;
        }
        return i2;
    }

    public Unit n(erj erjVar) {
        e6x e6xVar = (e6x) this.e;
        e6xVar.l(((y44) ((e6x) ((l24) this.b).a).getValue()).getReducer$ui().invoke((jrj) e6xVar.getValue(), erjVar, (ofy) this.d));
        Unit unit = Unit.a;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return unit;
    }

    @Override // defpackage.lo20
    public Cancelable o(lng lngVar, do20 do20Var) {
        final zks zksVar = new zks();
        els elsVar = new els();
        CameraState cameraState = ((MapboxMap) this.d).getCameraState();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        final zks zksVar2 = new zks();
        zksVar2.b = true;
        final k54 k54VarB = lngVar.B(new rs8(elsVar, this, linkedHashSet, cameraState, zksVar2, zksVar, do20Var));
        return new Cancelable(zksVar2, this, k54VarB) { // from class: ss8
            public final /* synthetic */ zks b;
            public final /* synthetic */ g7 c;

            @Override // com.mapbox.common.Cancelable
            public final void cancel() {
                this.a.b = true;
                byte b = 0;
                this.b.b = false;
                g7 g7Var = this.c;
                AnimatorSet animatorSet = (AnimatorSet) g7Var.e;
                if (animatorSet != null) {
                    AnimationThreadController.INSTANCE.postOnAnimatorThread(new us8(animatorSet, g7Var, b));
                    g7Var.e = null;
                }
            }
        };
    }

    public void p() {
        AccessToken accessToken = (AccessToken) this.d;
        if (accessToken == null) {
            return;
        }
        byte b = 0;
        if (((AtomicBoolean) this.e).compareAndSet(false, true)) {
            this.f = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            e7 e7Var = new e7();
            b7 b7Var = new b7((byte) 0, atomicBoolean, hashSet, hashSet2, hashSet3);
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            String str = e4f.j;
            e4f e4fVarN = jq6.N(accessToken, "me/permissions", b7Var);
            e4fVarN.d = bundle;
            v4g v4gVar = v4g.GET;
            e4fVarN.k(v4gVar);
            c7 c7Var = new c7(e7Var, b);
            String str2 = accessToken.l;
            if (str2 == null) {
                str2 = "facebook";
            }
            byte b2 = 22;
            f7 e3oVar = str2.equals("instagram") ? new e3o(b2) : new gjk(b2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("grant_type", e3oVar.c());
            bundle2.putString("client_id", accessToken.i);
            bundle2.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            e4f e4fVarN2 = jq6.N(accessToken, e3oVar.M(), c7Var);
            e4fVarN2.d = bundle2;
            e4fVarN2.k(v4gVar);
            g4f g4fVar = new g4f(e4fVarN, e4fVarN2);
            d7 d7Var = new d7(e7Var, accessToken, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            ArrayList arrayList = g4fVar.e;
            if (!arrayList.contains(d7Var)) {
                arrayList.add(d7Var);
            }
            roy.j(g4fVar);
            new f4f(g4fVar).executeOnExecutor(y8c.c(), new Void[0]);
        }
    }

    public void q(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (((HashMap) this.c)) {
            try {
                w3j w3jVar = new w3j(broadcastReceiver, intentFilter);
                ArrayList arrayList = (ArrayList) ((HashMap) this.c).get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    ((HashMap) this.c).put(broadcastReceiver, arrayList);
                }
                arrayList.add(w3jVar);
                for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                    String action = intentFilter.getAction(i2);
                    ArrayList arrayList2 = (ArrayList) ((HashMap) this.d).get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        ((HashMap) this.d).put(action, arrayList2);
                    }
                    arrayList2.add(w3jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(ws2 ws2Var, cr00 cr00Var) {
        br00 br00Var = (br00) this.f;
        qv2 qv2Var = (qv2) this.b;
        String str = (String) this.c;
        if (str == null) {
            k530.j("Null transportName");
            return;
        }
        vo00 vo00Var = (vo00) this.e;
        if (vo00Var == null) {
            k530.j("Null transformer");
            return;
        }
        zaa zaaVar = (zaa) this.d;
        kq8 kq8Var = br00Var.c;
        qv2 qv2VarB = qv2Var.b(ws2Var.b);
        xs2 xs2Var = new xs2();
        xs2Var.i = new HashMap();
        xs2Var.g = Long.valueOf(br00Var.a.a());
        xs2Var.h = Long.valueOf(br00Var.b.a());
        xs2Var.b = str;
        xs2Var.f = new paa(zaaVar, (byte[]) vo00Var.apply(ws2Var.a));
        xs2Var.d = null;
        bcr bcrVar = ws2Var.c;
        if (bcrVar != null) {
            xs2Var.e = bcrVar.a();
        }
        kq8Var.b.execute(new iq8(kq8Var, qv2VarB, cr00Var, xs2Var.b(), (byte) 0));
    }

    public void s(Intent intent) {
        String str;
        synchronized (((HashMap) this.c)) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(((Context) this.b).getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList = (ArrayList) ((HashMap) this.d).get(intent.getAction());
                if (arrayList != null) {
                    if (z) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        w3j w3jVar = (w3j) arrayList.get(i2);
                        if (z) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + w3jVar.a);
                        }
                        if (w3jVar.c) {
                            if (z) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList;
                        } else {
                            int iMatch = w3jVar.a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(w3jVar);
                                w3jVar.c = true;
                            } else {
                                arrayList = arrayList;
                                if (z) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = "action";
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : LinkHeader.Parameters.Type;
                                    } else {
                                        str = "data";
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i2++;
                        arrayList = arrayList;
                    }
                    if (arrayList2 != null) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ((w3j) arrayList2.get(i3)).c = false;
                        }
                        ((ArrayList) this.e).add(new p9b(intent, arrayList2, (byte) 20));
                        if (!((v3j) this.f).hasMessages(1)) {
                            ((v3j) this.f).sendEmptyMessage(1);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(y8c.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        ((g7) this.b).s(intent);
    }

    public void u(AccessToken accessToken, boolean z) {
        boolean zEquals;
        AccessToken accessToken2 = (AccessToken) this.d;
        this.d = accessToken;
        ((AtomicBoolean) this.e).set(false);
        this.f = new Date(0L);
        if (z) {
            SharedPreferences sharedPreferences = ((z6) this.c).a;
            if (accessToken != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.a().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                bb20.p(y8c.a());
            }
        }
        if (accessToken2 == null) {
            zEquals = accessToken == null;
        } else {
            zEquals = accessToken2.equals(accessToken);
        }
        if (zEquals) {
            return;
        }
        t(accessToken2, accessToken);
        Context contextA = y8c.a();
        Date date = AccessToken.m;
        AccessToken accessTokenW = hzg.w();
        AlarmManager alarmManager = (AlarmManager) contextA.getSystemService("alarm");
        if (hzg.A()) {
            if ((accessTokenW == null ? null : accessTokenW.b) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextA, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenW.b.getTime(), PendingIntent.getBroadcast(contextA, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }

    public Unit v(f44 f44Var) {
        e6x e6xVar = (e6x) this.e;
        e6xVar.l(((y44) ((e6x) ((l24) this.b).a).getValue()).getSetter$ui().invoke((jrj) e6xVar.getValue(), f44Var));
        Unit unit = Unit.a;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return unit;
    }

    public void w(BroadcastReceiver broadcastReceiver) {
        synchronized (((HashMap) this.c)) {
            try {
                ArrayList arrayList = (ArrayList) ((HashMap) this.c).remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    w3j w3jVar = (w3j) arrayList.get(size);
                    w3jVar.d = true;
                    for (int i2 = 0; i2 < w3jVar.a.countActions(); i2++) {
                        String action = w3jVar.a.getAction(i2);
                        ArrayList arrayList2 = (ArrayList) ((HashMap) this.d).get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                w3j w3jVar2 = (w3j) arrayList2.get(size2);
                                if (w3jVar2.b == broadcastReceiver) {
                                    w3jVar2.d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                ((HashMap) this.d).remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public g7(v91 v91Var) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public g7(l24 l24Var, Resources resources, ofy ofyVar, anc ancVar) {
        l24Var.getClass();
        resources.getClass();
        ofyVar.getClass();
        this.b = l24Var;
        this.c = resources;
        this.d = ofyVar;
        u7k u7kVarE0 = isg.e0(l24Var.b, resources);
        boolean z = l24Var.d;
        vie vieVarU = ancVar.u();
        double d = vieVarU != null ? vieVarU.b : 0.0d;
        vie vieVarU2 = ancVar.u();
        double d2 = vieVarU2 != null ? vieVarU2.c : 0.0d;
        Double d3 = l24Var.g;
        double dDoubleValue = d3 != null ? d3.doubleValue() : 8.0d;
        double d4 = d2;
        Double dValueOf = Double.valueOf(d);
        Double dValueOf2 = Double.valueOf(d4);
        Double dValueOf3 = Double.valueOf(dDoubleValue);
        d44 d44Var = d44.a;
        e6x e6xVarO = al6.O(new jrj(dValueOf, dValueOf2, null, null, null, dValueOf3, null, null, u7kVarE0, null, d44Var, d44Var, false, true, false, z, true));
        this.e = e6xVarO;
        if (ancVar.u() == null) {
            tfj.i(ofyVar.a(), "MapCameraController", "Initializing map with no known location", luv.b(pfj.a), 4);
        }
        this.f = oo3.s(e6xVarO);
    }

    public g7(xs2 xs2Var, xs8 xs8Var) {
        this.b = new kjk(xs2Var);
        this.c = isg.D((MapController) xs2Var.g);
        this.d = (MapboxMap) xs2Var.c;
    }

    public g7(Layout layout) {
        this.b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iQ = StringsKt.Q(((Layout) this.b).getText(), '\n', length, 4);
            length = iQ < 0 ? ((Layout) this.b).getText().length() : iQ + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.b).getText().length());
        this.c = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        this.d = arrayList2;
        this.e = new boolean[((ArrayList) this.c).size()];
        ((ArrayList) this.c).size();
    }

    public g7(qv2 qv2Var, String str, zaa zaaVar, vo00 vo00Var, br00 br00Var) {
        this.b = qv2Var;
        this.c = str;
        this.d = zaaVar;
        this.e = vo00Var;
        this.f = br00Var;
    }

    public g7(ceh cehVar, Function0 function0, Function0 function1, Function0 function2) {
        cehVar.getClass();
        this.b = cehVar;
        this.c = function0;
        this.d = function1;
        this.e = function2;
    }

    public g7(g7 g7Var, z6 z6Var) {
        g7Var.getClass();
        this.b = g7Var;
        this.c = z6Var;
        this.e = new AtomicBoolean(false);
        this.f = new Date(0L);
    }

    public g7(g0r g0rVar, wvh wvhVar, wvh wvhVar2, to6 to6Var, io6 io6Var) {
        g0rVar.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.b = g0rVar;
        this.c = wvhVar;
        this.d = wvhVar2;
        this.e = to6Var;
        this.f = io6Var;
    }

    public g7(Context context) {
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.b = context;
        this.f = new v3j(this, context.getMainLooper());
    }

    public g7(yg5 yg5Var) {
        this.b = CollectionsKt.O0(yg5Var.a);
        this.c = CollectionsKt.O0(yg5Var.b);
        this.d = CollectionsKt.O0(yg5Var.c);
        this.e = CollectionsKt.O0(yg5Var.d);
        this.f = CollectionsKt.O0(yg5Var.e);
    }
}
