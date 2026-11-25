package defpackage;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hze {
    public final Context a;
    public final z340 b;
    public final io6 c;

    public hze(Context context, z340 z340Var, io6 io6Var) {
        io6Var.getClass();
        this.a = context;
        this.b = z340Var;
        this.c = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Uri uri, yk6 yk6Var) {
        fze fzeVar;
        if (yk6Var instanceof fze) {
            fzeVar = (fze) yk6Var;
            int i = fzeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fzeVar.j = i - Level.ALL_INT;
            } else {
                fzeVar = new fze(this, yk6Var);
            }
        } else {
            fzeVar = new fze(this, yk6Var);
        }
        Object objK0 = fzeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fzeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            hkd hkdVar = new hkd(this, uri, continuation, (byte) 22);
            fzeVar.j = 1;
            objK0 = ln1.K0(this.c, hkdVar, fzeVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(File file, yk6 yk6Var) {
        gze gzeVar;
        if (yk6Var instanceof gze) {
            gzeVar = (gze) yk6Var;
            int i = gzeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gzeVar.j = i - Level.ALL_INT;
            } else {
                gzeVar = new gze(this, yk6Var);
            }
        } else {
            gzeVar = new gze(this, yk6Var);
        }
        Object objK0 = gzeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gzeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            hkd hkdVar = new hkd(this, file, continuation, (byte) 23);
            gzeVar.j = 1;
            objK0 = ln1.K0(this.c, hkdVar, gzeVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    public final Object c(Uri uri, Function0 function0) throws Throwable {
        Object fctVar;
        long jH0;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            ect ectVar = gct.c;
            mediaMetadataRetriever.setDataSource(this.a, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            Long lP0 = strExtractMetadata != null ? StringsKt.p0(10, strExtractMetadata) : null;
            if (lP0 != null) {
                vu9 vu9Var = wu9.c;
                jH0 = bb20.H0(lP0.longValue(), cv9.MILLISECONDS);
            } else {
                wu9.c.getClass();
                jH0 = 0;
            }
            long j = jH0;
            long jLongValue = ((Number) function0.invoke()).longValue();
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
            int iIntValue = 0;
            int iIntValue2 = (strExtractMetadata2 == null || (intOrNull3 = StringsKt.toIntOrNull(strExtractMetadata2)) == null) ? 0 : intOrNull3.intValue();
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
            int iIntValue3 = (strExtractMetadata3 == null || (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull2.intValue();
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
            if (strExtractMetadata4 != null && (intOrNull = StringsKt.toIntOrNull(strExtractMetadata4)) != null) {
                iIntValue = intOrNull.intValue();
            }
            fctVar = new wh20(j, jLongValue, iIntValue2, iIntValue3, iIntValue, Intrinsics.f(mediaMetadataRetriever.extractMetadata(17), "yes"), m3h.a(mediaMetadataRetriever.extractMetadata(23)), ypk.a(mediaMetadataRetriever.extractMetadata(5)));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null && (thB instanceof CancellationException)) {
            throw thB;
        }
        mediaMetadataRetriever.release();
        return fctVar;
    }
}
