package defpackage;

import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;
import javax.crypto.SealedObject;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class et10 extends lwx implements Function2 {
    public final /* synthetic */ InputStream h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et10(InputStream inputStream, Continuation continuation) {
        super(2, continuation);
        this.h = inputStream;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new et10(this.h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((et10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws IOException {
        byte[] byteArray;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        int i = Build.VERSION.SDK_INT;
        InputStream inputStream = this.h;
        if (i >= 33) {
            byteArray = inputStream.readAllBytes();
        } else {
            ft10 ft10Var = ft10.a;
            inputStream.getClass();
            byte[] bArr = new byte[4096];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    try {
                        int i2 = inputStream.read(bArr, 0, 4096);
                        if (i2 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vbh.o(inputStream, th3);
                        throw th4;
                    }
                }
            }
            Unit unit = Unit.a;
            vbh.o(inputStream, null);
            byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            byteArrayOutputStream.close();
        }
        ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArray));
        try {
            Object object = objectInputStream.readObject();
            SealedObject sealedObject = object instanceof SealedObject ? (SealedObject) object : null;
            objectInputStream.close();
            Serializable serializableV = yg8.v(sealedObject);
            return Base64.getDecoder().decode(serializableV instanceof String ? (String) serializableV : null);
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                vbh.o(objectInputStream, th5);
                throw th6;
            }
        }
    }
}
