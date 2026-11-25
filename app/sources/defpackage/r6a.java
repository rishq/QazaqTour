package defpackage;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r6a {
    public static final r6a b = new r6a();
    public final xzo a = env.a;

    public static long a(emv emvVar) {
        List annotations = emvVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (Object obj : annotations) {
            if (obj instanceof nb3) {
                arrayList.add(obj);
            }
        }
        nb3 nb3Var = (nb3) CollectionsKt.firstOrNull(arrayList);
        if (nb3Var != null) {
            return nb3Var.uid();
        }
        wg3.l(d6e.B("Type '", emvVar.i(), "' has no @CacheVersion and cannot be stored with EmbraceBinary."));
        return 0L;
    }

    public final Object b(egh eghVar, BufferedInputStream bufferedInputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        long j = dataInputStream.readLong();
        long jA = a(eghVar.getDescriptor());
        if (j == jA) {
            return eghVar.deserialize(new q78(dataInputStream, 0, this.a));
        }
        throw new SerializationException(hza.c(jA, " expected=", ". Treat as a cache miss.", u.t(j, "EmbraceBinary cache version mismatch for '", eghVar.getDescriptor().i(), "': stored=")));
    }
}
