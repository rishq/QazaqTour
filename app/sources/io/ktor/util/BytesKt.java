package io.ktor.util;

import com.mapbox.maps.MapboxMap;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "", MapboxMap.QFE_OFFSET, "", "readShort", "([BI)S", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BytesKt {
    @InternalAPI
    public static final short readShort(byte[] bArr, int i) {
        bArr.getClass();
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }
}
