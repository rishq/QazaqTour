package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import ch.qos.logback.classic.Level;
import com.bumptech.glide.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y6x {
    public static final y6x a = new y6x();

    public static File a(long j, Context context) {
        context.getClass();
        return new File(new File(String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)).concat("/static_map_images")), d6e.j(j, "static-map-", ".png"));
    }

    public static Unit b(Bitmap bitmap, long j, Context context) {
        try {
            if (!o2o.B()) {
                y.h("StaticMapWorker", "cannot create image file -- external storage not available");
                return Unit.a;
            }
            new File(String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)).concat("/static_map_images")).mkdirs();
            File fileA = a(j, context);
            if (fileA.exists()) {
                fileA.delete();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileA);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e) {
                y.b("StaticMapWorker", "Error saving static map to file. Remote Id = " + j, e);
            }
        } catch (IOException e2) {
            y.b("StaticMapWorker", "Error saving static map to file. Remote Id = " + j, e2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Long l, Context context, yk6 yk6Var) {
        x6x x6xVar;
        Object fctVar;
        if (yk6Var instanceof x6x) {
            x6xVar = (x6x) yk6Var;
            int i = x6xVar.j;
            if ((i & Level.ALL_INT) != 0) {
                x6xVar.j = i - Level.ALL_INT;
            } else {
                x6xVar = new x6x(this, yk6Var);
            }
        } else {
            x6xVar = new x6x(this, yk6Var);
        }
        Object obj = x6xVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x6xVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                if (l != null && l.longValue() != 0) {
                    y.a("StaticMapWorker", "Saving static map image for remote id " + l);
                    String strF = obq.f(context, l);
                    ect ectVar = gct.c;
                    Object obj2 = a.c(context).f().A(strF).C().get();
                    obj2.getClass();
                    long jLongValue = l.longValue();
                    x6xVar.j = 1;
                    if (b((Bitmap) obj2, jLongValue, context) == vo6Var) {
                        return vo6Var;
                    }
                }
                return Unit.a;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            y.b("StaticMapWorker", "Error saving static map to file", gct.b(fctVar));
        }
        return Unit.a;
    }
}
