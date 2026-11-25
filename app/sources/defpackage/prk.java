package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class prk implements n78 {
    public static final String[] e = {"_data"};
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;

    public /* synthetic */ prk(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.n78
    public final Class a() {
        switch (this.b) {
            case 0:
                return File.class;
            case 1:
                return ((uq3) this.d).a();
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.n78
    public final c98 b() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return c98.LOCAL;
    }

    @Override // defpackage.n78
    public final void c() {
        switch (this.b) {
            case 0:
            case 1:
                break;
            default:
                try {
                    ((ByteArrayInputStream) this.d).close();
                } catch (IOException unused) {
                    return;
                }
                break;
        }
    }

    @Override // defpackage.n78
    public final void cancel() {
        byte b = this.b;
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ContentResolver contentResolver = ((Context) obj).getContentResolver();
                Uri uri = (Uri) this.d;
                Cursor cursorQuery = contentResolver.query(uri, e, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    m78Var.n(new File(string));
                    return;
                }
                m78Var.f(new FileNotFoundException("Failed to find file path for: " + uri));
                return;
            case 1:
                m78Var.n(((uq3) this.d).M((byte[]) obj));
                return;
            default:
                try {
                    ByteArrayInputStream byteArrayInputStreamB = hw5.b((String) obj);
                    this.d = byteArrayInputStreamB;
                    m78Var.n(byteArrayInputStreamB);
                    return;
                } catch (IllegalArgumentException e2) {
                    m78Var.f(e2);
                    return;
                }
        }
    }

    public prk(String str, hw5 hw5Var) {
        this.b = (byte) 2;
        this.c = str;
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }
}
