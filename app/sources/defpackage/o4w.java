package defpackage;

import android.os.Parcel;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.Closeable;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o4w {
    public static final o4w a = new o4w();

    public final <U> U a(Parcel parcel, Function1<? super byte[], ? extends U> function1) {
        parcel.getClass();
        function1.getClass();
        Closeable closeable = (Closeable) SharedMemory.CREATOR.createFromParcel(parcel);
        try {
            ByteBuffer byteBufferMapReadOnly = ((SharedMemory) closeable).mapReadOnly();
            byteBufferMapReadOnly.getClass();
            byte[] bArr = new byte[byteBufferMapReadOnly.remaining()];
            byteBufferMapReadOnly.get(bArr);
            U u = (U) function1.invoke(bArr);
            vbh.o(closeable, null);
            return u;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(closeable, th);
                throw th2;
            }
        }
    }

    public final void b(String str, byte[] bArr, Parcel parcel, int i) throws ErrnoException {
        str.getClass();
        bArr.getClass();
        parcel.getClass();
        SharedMemory sharedMemoryCreate = SharedMemory.create(str, bArr.length);
        try {
            int i2 = OsConstants.PROT_READ;
            sharedMemoryCreate.setProtect(OsConstants.PROT_WRITE | i2);
            sharedMemoryCreate.mapReadWrite().put(bArr);
            sharedMemoryCreate.setProtect(i2);
            sharedMemoryCreate.writeToParcel(parcel, i);
            Unit unit = Unit.a;
            vbh.o(sharedMemoryCreate, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(sharedMemoryCreate, th);
                throw th2;
            }
        }
    }
}
