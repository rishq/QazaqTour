package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rc3 implements cvc {
    public final /* synthetic */ byte a;
    public final dbo b;
    public final Object c;

    public /* synthetic */ rc3(Object obj, dbo dboVar, byte b) {
        this.a = b;
        this.c = obj;
        this.b = dboVar;
    }

    @Override // defpackage.cvc
    public final Object a(Continuation continuation) {
        byte b = this.a;
        Object obj = this.c;
        dbo dboVar = this.b;
        switch (b) {
            case 0:
                return new is9(new BitmapDrawable(dboVar.a.getResources(), (Bitmap) obj), false, b98.MEMORY);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    fm3 fm3Var = new fm3();
                    fm3Var.write(byteBuffer);
                    return new htw(new atw(fm3Var, new da8(dboVar.a, (byte) 2), null), null, b98.MEMORY);
                } finally {
                    byteBuffer.position(0);
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = i.a;
                boolean z = bitmapDrawable instanceof VectorDrawable;
                if (z) {
                    bitmapDrawable = new BitmapDrawable(dboVar.a.getResources(), uwm.n(bitmapDrawable, dboVar.b, dboVar.d, dboVar.e, dboVar.f));
                }
                return new is9(bitmapDrawable, z, b98.MEMORY);
        }
    }
}
