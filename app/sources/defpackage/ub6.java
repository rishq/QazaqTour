package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ub6 implements tb6, vb6 {
    public final /* synthetic */ byte a = 0;
    public ClipData b;
    public byte c;
    public int d;
    public Uri e;
    public Bundle f;

    public ub6(ub6 ub6Var) {
        ClipData clipData = ub6Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = ub6Var.c;
        oo3.y(b, 0, 5, "source");
        this.c = b;
        int i = ub6Var.d;
        if ((i & 1) != i) {
            s4f.d("Requested flags 0x", Integer.toHexString(i), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.d = i;
        this.e = ub6Var.e;
        this.f = ub6Var.f;
    }

    @Override // defpackage.vb6
    public int a() {
        return this.d;
    }

    @Override // defpackage.tb6
    public void b(Uri uri) {
        this.e = uri;
    }

    @Override // defpackage.tb6
    public wb6 build() {
        return new wb6(new ub6(this));
    }

    @Override // defpackage.vb6
    public int c() {
        return this.c;
    }

    @Override // defpackage.vb6
    public ContentInfo d() {
        return null;
    }

    @Override // defpackage.vb6
    public ClipData e() {
        return this.b;
    }

    @Override // defpackage.tb6
    public void f(int i) {
        this.d = i;
    }

    @Override // defpackage.tb6
    public void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.a) {
            case 1:
                Uri uri = this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.b.getDescription());
                sb.append(", source=");
                byte b = this.c;
                if (b == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (b == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (b == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (b == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (b != 4) {
                    strValueOf = b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i = this.d;
                sb.append((i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return u.p(sb, this.f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ub6() {
    }
}
