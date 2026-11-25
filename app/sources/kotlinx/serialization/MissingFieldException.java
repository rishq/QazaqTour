package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/MissingFieldException;", "Lkotlinx/serialization/SerializationException;", "org.jetbrains.kotlinx:kotlinx-serialization-core"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MissingFieldException extends SerializationException {
    public final List b;
    public final String c;

    public MissingFieldException(String str, String str2, Throwable th, List list) {
        super(str, th);
        this.b = list;
        this.c = str2;
    }
}
