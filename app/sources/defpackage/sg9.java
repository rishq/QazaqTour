package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sg9 implements n78 {
    public final Resources.Theme b;
    public final Resources c;
    public final rg9 d;
    public final int e;
    public Object f;

    public sg9(Resources.Theme theme, Resources resources, rg9 rg9Var, int i) {
        this.b = theme;
        this.c = resources;
        this.d = rg9Var;
        this.e = i;
    }

    @Override // defpackage.n78
    public final Class a() {
        switch (this.d.a) {
            case 0:
                return AssetFileDescriptor.class;
            case 1:
                return Drawable.class;
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.n78
    public final c98 b() {
        return c98.LOCAL;
    }

    @Override // defpackage.n78
    public final void c() {
        Object obj = this.f;
        if (obj != null) {
            try {
                switch (this.d.a) {
                    case 0:
                        ((AssetFileDescriptor) obj).close();
                        break;
                    case 1:
                        break;
                    default:
                        ((InputStream) obj).close();
                        break;
                }
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        Object objOpenRawResourceFd;
        try {
            rg9 rg9Var = this.d;
            Resources.Theme theme = this.b;
            Resources resources = this.c;
            int i = this.e;
            switch (rg9Var.a) {
                case 0:
                    objOpenRawResourceFd = resources.openRawResourceFd(i);
                    break;
                case 1:
                    Context context = rg9Var.b;
                    objOpenRawResourceFd = doj.B(context, context, i, theme);
                    break;
                default:
                    objOpenRawResourceFd = resources.openRawResource(i);
                    break;
            }
            this.f = objOpenRawResourceFd;
            m78Var.n(objOpenRawResourceFd);
        } catch (Resources.NotFoundException e) {
            m78Var.f(e);
        }
    }

    @Override // defpackage.n78
    public final void cancel() {
    }
}
