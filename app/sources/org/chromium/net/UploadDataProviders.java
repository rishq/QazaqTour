package org.chromium.net;

import android.os.ParcelFileDescriptor;
import defpackage.tg10;
import defpackage.ug10;
import defpackage.vg10;
import defpackage.xg10;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(byte[] bArr) {
        return new vg10(ByteBuffer.wrap(bArr, 0, bArr.length).slice());
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return new xg10(new ug10(parcelFileDescriptor, (byte) 0));
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new vg10(byteBuffer.slice());
    }

    public static UploadDataProvider create(byte[] bArr, int i, int i2) {
        return new vg10(ByteBuffer.wrap(bArr, i, i2).slice());
    }

    public static UploadDataProvider create(File file) {
        return new xg10(new tg10(file));
    }
}
