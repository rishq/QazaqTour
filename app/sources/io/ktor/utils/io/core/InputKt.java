package io.ktor.utils.io.core;

import com.mapbox.maps.MapboxMap;
import defpackage.ssw;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u0019\u0010\f\u001a\u00020\t*\u00060\u0000j\u0002`\u00018F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b*\n\u0010\r\"\u00020\u00002\u00020\u0000¨\u0006\u000e"}, d2 = {"Lssw;", "Lio/ktor/utils/io/core/Input;", "", "buffer", "", MapboxMap.QFE_OFFSET, "length", "readAvailable", "(Lssw;[BII)I", "", "getEndOfInput", "(Lssw;)Z", "endOfInput", "Input", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InputKt {
    public static final boolean getEndOfInput(ssw sswVar) {
        sswVar.getClass();
        return sswVar.x0();
    }

    public static final int readAvailable(ssw sswVar, byte[] bArr, int i, int i2) {
        sswVar.getClass();
        bArr.getClass();
        int iZ0 = sswVar.z0(bArr, i, i2 + i);
        if (iZ0 == -1) {
            return 0;
        }
        return iZ0;
    }

    public static /* synthetic */ int readAvailable$default(ssw sswVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(sswVar, bArr, i, i2);
    }
}
