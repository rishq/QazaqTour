package defpackage;

import android.util.Base64OutputStream;
import android.view.View;
import androidx.media3.common.a;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ak3 implements yj3, x3o, dr1, bw30 {
    public final /* synthetic */ byte b = 2;
    public final int c;
    public int d;
    public final Object e;

    public ak3(ok50 ok50Var, r670 r670Var) {
        rd50 rd50Var = ok50Var.d;
        this.e = rd50Var;
        rd50Var.j(12);
        int iW = rd50Var.w();
        if ("audio/raw".equals(r670Var.m)) {
            int iO = vi50.o(r670Var.E) * r670Var.C;
            if (iW == 0 || iW % iO != 0) {
                uwm.T("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iO + ", stsz sample size: " + iW);
                iW = iO;
            }
        }
        this.c = iW == 0 ? -1 : iW;
        this.d = rd50Var.w();
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        View view2 = (View) this.e;
        int i = i530Var.a.i(519).b;
        int i2 = this.c;
        if (i2 >= 0) {
            view2.getLayoutParams().height = i2 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.d + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return i530Var;
    }

    @Override // defpackage.dr1
    public void a(int i, int i2, int i3) {
        int i4 = this.d == 0 ? this.c : 0;
        ((dr1) this.e).a(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.bw30
    public int b() {
        return this.c;
    }

    @Override // defpackage.dr1
    public void c(int i, int i2) {
        ((dr1) this.e).c(i + (this.d == 0 ? this.c : 0), i2);
    }

    @Override // defpackage.dr1
    public void d(Object obj, Function2 function2) {
        ((dr1) this.e).d(obj, function2);
    }

    @Override // defpackage.yj3
    public int e() {
        int i = this.c;
        return i == -1 ? ((lop) this.e).D() : i;
    }

    @Override // defpackage.dr1
    public void f(int i, Object obj) {
        ((dr1) this.e).f(i + (this.d == 0 ? this.c : 0), obj);
    }

    @Override // defpackage.bw30
    public int g() {
        return this.d;
    }

    @Override // defpackage.bw30
    public int i() {
        int i = this.c;
        return i == -1 ? ((rd50) this.e).w() : i;
    }

    @Override // defpackage.dr1
    public Object j() {
        return ((dr1) this.e).j();
    }

    @Override // defpackage.dr1
    public void k(int i, Object obj) {
        ((dr1) this.e).k(i + (this.d == 0 ? this.c : 0), obj);
    }

    @Override // defpackage.dr1
    public void l(Object obj) {
        this.d++;
        ((dr1) this.e).l(obj);
    }

    @Override // defpackage.dr1
    public void m() {
        ((dr1) this.e).m();
    }

    @Override // defpackage.yj3
    public int n() {
        return this.c;
    }

    @Override // defpackage.yj3
    public int o() {
        return this.d;
    }

    public byte p(int i, int i2) {
        return ((byte[][]) this.e)[i2][i];
    }

    @Override // defpackage.dr1
    public void q() {
        if (this.d <= 0) {
            wk5.a("OffsetApplier up called with no corresponding down");
        }
        this.d--;
        ((dr1) this.e).q();
    }

    public int r() {
        return this.d;
    }

    public Function0 s() {
        return (Function0) this.e;
    }

    public int t() {
        return this.c;
    }

    public String toString() {
        switch (this.b) {
            case 2:
                int i = this.c;
                int i2 = this.d;
                StringBuilder sb = new StringBuilder((i * 2 * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.e)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i, int i2, int i3) {
        ((byte[][]) this.e)[i2][i] = (byte) i3;
    }

    public void v(int i, int i2, boolean z) {
        ((byte[][]) this.e)[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public String w(ArrayList arrayList, ArrayList arrayList2) {
        boolean z;
        int i;
        int i2 = this.d;
        Collections.sort(arrayList2, new yj30((byte) 12));
        HashSet hashSet = new HashSet();
        loop0: for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String[] strArrSplit = Normalizer.normalize((CharSequence) arrayList.get(((e640) arrayList2.get(i3)).e), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                    String str = strArrSplit[i4];
                    if (str.contains("'")) {
                        StringBuilder sb = new StringBuilder(str);
                        int i5 = 1;
                        boolean z2 = false;
                        while (true) {
                            int i6 = i5 + 2;
                            if (i6 > sb.length()) {
                                break;
                            }
                            if (sb.charAt(i5) == '\'') {
                                char c = ' ';
                                if (sb.charAt(i5 - 1) != ' ') {
                                    int i7 = i5 + 1;
                                    if (sb.charAt(i7) == 's' || sb.charAt(i7) == 'S') {
                                        if (i6 != sb.length()) {
                                            c = ' ';
                                            if (sb.charAt(i6) == ' ') {
                                            }
                                        } else {
                                            c = ' ';
                                        }
                                        sb.insert(i5, c);
                                        i5 = i6;
                                    } else {
                                        c = ' ';
                                    }
                                    sb.setCharAt(i5, c);
                                } else {
                                    sb.setCharAt(i5, c);
                                }
                                z2 = true;
                            }
                            i5++;
                        }
                        z = true;
                        String string = z2 ? sb.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    } else {
                        z = true;
                    }
                    String[] strArrG0 = egj.g0(str, z);
                    if (strArrG0.length >= i2) {
                        int i8 = 0;
                        while (true) {
                            int length = strArrG0.length;
                            i = this.c;
                            if (i8 >= length) {
                                break;
                            }
                            String strConcat = "";
                            for (int i9 = 0; i9 < i2; i9++) {
                                int i10 = i8 + i9;
                                if (i10 >= strArrG0.length) {
                                    break;
                                }
                                if (i9 > 0) {
                                    strConcat = strConcat.concat(ServerSentEventKt.SPACE);
                                }
                                strConcat = strConcat.concat(String.valueOf(strArrG0[i10]));
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= i) {
                                break loop0;
                            }
                            i8++;
                        }
                        if (hashSet.size() >= i) {
                            break loop0;
                        }
                    }
                }
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((h640) this.e).g((String) it.next()));
            } catch (IOException e) {
                zvz.U("Error while writing hash to byteStream", e);
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException e2) {
            zvz.U("HashManager: Unable to convert to Base64.", e2);
        }
        try {
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException e3) {
            zvz.U("HashManager: Unable to convert to Base64.", e3);
            return "";
        }
    }

    public ak3(int i, int i2, int i3) {
        this.c = i;
        i2 = (i2 > 64 || i2 < 0) ? 64 : i2;
        if (i3 <= 0) {
            this.d = 1;
        } else {
            this.d = i3;
        }
        this.e = new h640(i2);
    }

    public ak3(int i, int i2) {
        this.e = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.c = i;
        this.d = i2;
    }

    public ak3(int i, int i2, List list) {
        list.getClass();
        this.c = i;
        this.d = i2;
        this.e = list;
    }

    public ak3(byte[] bArr, int i, int i2) {
        this.e = bArr;
        this.c = i;
        this.d = i2;
    }

    public ak3(dr1 dr1Var, int i) {
        this.e = dr1Var;
        this.c = i;
    }

    public ak3(int i, int i2, Function0 function0) {
        this.c = i;
        this.d = i2;
        this.e = function0;
    }

    public ak3(View view, int i, int i2) {
        this.c = i;
        this.e = view;
        this.d = i2;
    }

    public ak3(ncl nclVar, a aVar) {
        lop lopVar = nclVar.d;
        this.e = lopVar;
        lopVar.M(12);
        int iD = lopVar.D();
        if ("audio/raw".equals(aVar.p)) {
            int iT = va20.t(aVar.M) * aVar.J;
            if (iD % iT != 0) {
                sm30.I("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iT + ", stsz sample size: " + iD);
                iD = iT;
            }
        }
        this.c = iD == 0 ? -1 : iD;
        this.d = lopVar.D();
    }
}
