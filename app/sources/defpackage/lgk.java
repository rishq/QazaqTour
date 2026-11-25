package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.OfflineSwitchObserver;
import com.mapbox.common.module.MapboxHttpClient;
import com.mapbox.maps.AsyncOperationResultCallback;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lgk implements AsyncOperationResultCallback, OfflineSwitchObserver, g5d, kcg, gwc, t3e, nyq, x3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lgk(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.g5d
    public void a(float f) {
        wpk wpkVar = (wpk) this.c;
        uh20 uh20Var = wpkVar.k2.b;
        if (uh20Var.f != f) {
            uh20Var.f = f;
            uh20Var.c(false);
        }
        wpkVar.D0(wpkVar.N);
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 5:
                qcl qclVar = (qcl) obj2;
                bbz bbzVar = (bbz) obj;
                if (bbzVar != null && ((qclVar.b & 1024) == 0 || !gs4.e(bbzVar.g))) {
                    return bbzVar;
                }
                return null;
            case 6:
            case 10:
            case 12:
            case 19:
            case 24:
            default:
                obj.getClass();
                return (f36) ((ixn) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (Integer) ((t9l) obj2).invoke(obj);
            case 8:
                obj.getClass();
                ((t9l) obj2).invoke(obj);
                return 0;
            case 9:
                obj.getClass();
                return (List) ((t9l) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (lgw) ((rum) obj2).invoke(obj);
            case 13:
                obj.getClass();
                return (lgw) ((le2) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (njn) ((xfn) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (njn) ((qyj) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (njn) ((s2n) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (xd5) ((n58) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (xd5) ((egn) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (List) ((ixn) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (d26) ((ixn) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (List) ((ixn) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (lvp) ((ixn) obj2).invoke(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                return (f36) ((ixn) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                return (d26) ((ixn) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (g36) ((phg) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (List) ((ixn) obj2).invoke(obj);
        }
    }

    @Override // defpackage.gwc
    public void b(File file) {
        HashMap map;
        int i;
        HashMap map2;
        m6l m6lVar;
        HashMap map3;
        ArrayList<z6l> arrayList = (ArrayList) this.c;
        HashMap map4 = m6l.m;
        int i2 = 0;
        if (qp6.a.contains(fb20.class)) {
            map = null;
            break;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int iAvailable = fileInputStream.available();
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            byte[] bArr = new byte[iAvailable];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (iAvailable >= 4) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i3 = byteBufferWrap.getInt();
                int i4 = i3 + 4;
                if (iAvailable >= i4) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, 4, i3, Charsets.UTF_8));
                    JSONArray jSONArrayNames = jSONObject.names();
                    int length = jSONArrayNames.length();
                    String[] strArr = new String[length];
                    int i5 = length - 1;
                    if (i5 >= 0) {
                        int i6 = 0;
                        while (true) {
                            int i7 = i6 + 1;
                            strArr[i6] = jSONArrayNames.getString(i6);
                            if (i7 > i5) {
                                break;
                            } else {
                                i6 = i7;
                            }
                        }
                    }
                    int i8 = 1;
                    if (length > 1) {
                        Arrays.sort(strArr);
                    }
                    map = new HashMap();
                    int i9 = 0;
                    while (i9 < length) {
                        String str = strArr[i9];
                        i9++;
                        if (str != null) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            int length2 = jSONArray.length();
                            int[] iArr = new int[length2];
                            int i10 = length2 - 1;
                            if (i10 >= 0) {
                                int i11 = i8;
                                int i12 = i2;
                                while (true) {
                                    int i13 = i12 + 1;
                                    int i14 = jSONArray.getInt(i12);
                                    iArr[i12] = i14;
                                    i11 *= i14;
                                    if (i13 > i10) {
                                        break;
                                    } else {
                                        i12 = i13;
                                    }
                                }
                                i = i11;
                            } else {
                                i = 1;
                            }
                            int i15 = i * 4;
                            int i16 = i4 + i15;
                            if (i16 <= iAvailable) {
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i4, i15);
                                byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                                snj snjVar = new snj(iArr);
                                byteBufferWrap2.asFloatBuffer().get(snjVar.c, 0, i);
                                map.put(str, snjVar);
                                i4 = i16;
                                i2 = 0;
                                i8 = 1;
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            qp6.a(fb20.class, th);
        }
        map = null;
        break;
        if (map == null) {
            map2 = null;
            break;
        }
        map2 = new HashMap();
        if (qp6.a.contains(m6l.class)) {
            map3 = null;
        } else {
            try {
                map3 = m6l.m;
            } catch (Throwable th2) {
                qp6.a(m6l.class, th2);
                map3 = null;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (map3.containsKey(entry.getKey()) && (str2 = (String) map3.get(entry.getKey())) == null) {
                map2 = null;
                break;
            }
            map2.put(str2, entry.getValue());
        }
        if (map2 == null) {
            m6lVar = null;
        } else {
            try {
                m6lVar = new m6l(map2);
            } catch (Exception unused2) {
                m6lVar = null;
            }
        }
        if (m6lVar != null) {
            for (z6l z6lVar : arrayList) {
                StringBuilder sb = new StringBuilder();
                sb.append(z6lVar.a);
                sb.append('_');
                String strQ = d6e.q(sb, "_rule", z6lVar.d);
                String str3 = z6lVar.c;
                qoi qoiVar = new qoi(z6lVar, m6lVar, (byte) 12);
                File file2 = new File(fb20.y(), strQ);
                if (str3 == null || file2.exists()) {
                    qoiVar.b(file2);
                } else {
                    new hwc(str3, file2, qoiVar).execute(new String[0]);
                }
            }
        }
    }

    @Override // defpackage.kcg
    public void i(lcg lcgVar) {
        r2l r2lVar = (r2l) this.c;
        synchronized (r2lVar.b) {
            r2lVar.d++;
        }
        r2lVar.f(lcgVar);
    }

    @Override // com.mapbox.maps.AsyncOperationResultCallback
    public void run(Expected expected) {
        mgk mgkVar = (mgk) this.c;
        expected.getClass();
        if (expected.isError()) {
            tfj.k(mgkVar.a.a(), "MapboxDebugTooling", rr4.j(expected.getError(), "Unable to clear Mapbox cache: "), null, null, null, 28);
        }
    }

    @Override // com.mapbox.common.OfflineSwitchObserver
    public void statusChanged(boolean z) {
        MapboxHttpClient.offlineObserver$lambda$1((MapboxHttpClient) this.c, z);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 6:
                obj.getClass();
                return ((Boolean) ((t9l) obj2).invoke(obj)).booleanValue();
            case 10:
                obj.getClass();
                return ((Boolean) ((i1m) obj2).invoke(obj)).booleanValue();
            case 12:
                obj.getClass();
                return ((Boolean) ((i1m) obj2).invoke(obj)).booleanValue();
            default:
                obj.getClass();
                return ((Boolean) ((ixn) obj2).invoke(obj)).booleanValue();
        }
    }
}
