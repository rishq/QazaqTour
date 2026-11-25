package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import co.datadome.sdk.ChallengeActivity;
import com.google.gson.JsonIOException;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gz3 implements h4e, g4r, f74, x3o, x3e, ObjectConstructor {
    public final /* synthetic */ byte b;

    public /* synthetic */ gz3(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void b(Object obj, String str) {
        throw new JsonIOException(str + obj);
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        dgh[] dghVarArr = ChallengeActivity.n;
        zng zngVarI = i530Var.a.i(647);
        zngVarI.getClass();
        view.setPadding(zngVarI.a, zngVarI.b, zngVarI.c, zngVarI.d);
        return i530.b;
    }

    @Override // defpackage.h4e
    public Object apply(Object obj) {
        switch (this.b) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return null;
            case 2:
            case 4:
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                return new s1p(th);
            case 3:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            case 5:
                return Boolean.FALSE;
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.b) {
            case 21:
                return new TreeMap();
            case 22:
                return new ConcurrentHashMap();
            case 23:
                return new ConcurrentSkipListMap();
            case 24:
                return new ArrayList();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new LinkedHashSet();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new TreeSet();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ArrayDeque();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ConstructorConstructor.lambda$newMapConstructor$3();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // defpackage.g4r
    public void f(cux cuxVar) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(cuxVar.b.getWidth(), cuxVar.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        cuxVar.a(surface, pg9.b(), new g54(surface, surfaceTexture, (byte) 0));
    }

    @Override // defpackage.f74
    public void cancel() {
    }
}
