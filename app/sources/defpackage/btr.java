package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class btr implements n78 {
    public static final String[] l = {"_data"};
    public final Context b;
    public final u6l c;
    public final u6l d;
    public final Uri e;
    public final int f;
    public final int g;
    public final bbo h;
    public final Class i;
    public volatile boolean j;
    public volatile n78 k;

    public btr(Context context, u6l u6lVar, u6l u6lVar2, Uri uri, int i, int i2, bbo bboVar, Class cls) {
        this.b = context.getApplicationContext();
        this.c = u6lVar;
        this.d = u6lVar2;
        this.e = uri;
        this.f = i;
        this.g = i2;
        this.h = bboVar;
        this.i = cls;
    }

    @Override // defpackage.n78
    public final Class a() {
        return this.i;
    }

    @Override // defpackage.n78
    public final c98 b() {
        return c98.LOCAL;
    }

    @Override // defpackage.n78
    public final void c() {
        n78 n78Var = this.k;
        if (n78Var != null) {
            n78Var.c();
        }
    }

    @Override // defpackage.n78
    public final void cancel() {
        this.j = true;
        n78 n78Var = this.k;
        if (n78Var != null) {
            n78Var.cancel();
        }
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) throws Throwable {
        try {
            n78 n78VarE = e();
            if (n78VarE == null) {
                m78Var.f(new IllegalArgumentException("Failed to build fetcher for: " + this.e));
            } else {
                this.k = n78VarE;
                if (this.j) {
                    cancel();
                } else {
                    n78VarE.d(o5rVar, m78Var);
                }
            }
        } catch (FileNotFoundException e) {
            m78Var.f(e);
        }
    }

    public final n78 e() throws Throwable {
        s6l s6lVarA;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Uri requireOriginal = this.e;
        Cursor cursor = null;
        bbo bboVar = this.h;
        int i = this.g;
        int i2 = this.f;
        Context context = this.b;
        if (zIsExternalStorageLegacy) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(requireOriginal, l, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + requireOriginal);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            s6lVarA = this.c.a(file, i2, i, bboVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + requireOriginal);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            s6lVarA = this.d.a(requireOriginal, i2, i, bboVar);
        }
        if (s6lVarA != null) {
            return s6lVarA.c;
        }
        return null;
    }
}
