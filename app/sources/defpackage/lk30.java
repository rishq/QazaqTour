package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMuxer;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lk30 extends lwx implements Function2 {
    public List h;
    public int i;
    public int j;
    public long k;
    public boolean l;
    public final /* synthetic */ qk30 m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk30(qk30 qk30Var, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.m = qk30Var;
        this.n = i;
        this.o = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new lk30(this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((lk30) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0379  */
    /* JADX WARN: Code duplicated, block: B:121:0x0386 A[LOOP:0: B:119:0x0380->B:121:0x0386, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x03af  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        int iIntValue;
        long jCurrentTimeMillis;
        Object objE;
        int i;
        List list;
        Iterator it;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.l;
        qk30 qk30Var = this.m;
        JSONObject jSONObject = null;
        if (!z) {
            hzg.W(obj);
            int i2 = qk30.c;
            qk30Var.getClass();
            pi30 pi30Var = pi30.b;
            Activity activityM = pi30.m();
            Context applicationContext = activityM != null ? activityM.getApplicationContext() : null;
            File file = applicationContext == null ? null : new File(applicationContext.getFilesDir(), "sprig/session/wireframes");
            File fileD = qk30.d();
            if (file == null || fileD == null) {
                si30 si30Var = si30.a;
                si30.c("[WireframeRenderer] Cannot render frames - directories unavailable", ezw.ERROR, 0, 4);
                return null;
            }
            File[] fileArrListFiles = file.listFiles(new kc9((byte) 3));
            List listP = fileArrListFiles != null ? w52.P(fileArrListFiles, new yj30((byte) 3)) : y9a.b;
            if (listP.isEmpty()) {
                si30 si30Var2 = si30.a;
                si30.c("[WireframeRenderer] No JSON files found to render", ezw.WARNING, 0, 4);
                return null;
            }
            si30 si30Var3 = si30.a;
            si30.c(d6e.h(listP.size(), "[WireframeRenderer] Started rendering ", " wireframes to bitmaps"), null, 0, 6);
            int iMax = this.n;
            int iMax2 = this.o;
            if (iMax <= 0 || iMax2 <= 0) {
                Iterator it2 = listP.iterator();
                while (it2.hasNext()) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(zxc.c((File) it2.next()));
                        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("rootView");
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("frame") : jSONObject;
                        int iOptInt = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optInt("width", 0) : 0;
                        int iOptInt2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optInt("height", 0) : 0;
                        JSONObject jSONObjectOptJSONObject5 = jSONObject2.optJSONObject("systemBars");
                        int iOptInt3 = (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject("statusBar")) == null) ? 0 : jSONObjectOptJSONObject2.optInt("height", 0);
                        int iOptInt4 = (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("navigationBar")) == null) ? 0 : jSONObjectOptJSONObject.optInt("height", 0);
                        iMax = Math.max(iMax, iOptInt);
                        iMax2 = Math.max(iMax2, iOptInt2 + iOptInt3 + iOptInt4);
                    } catch (Exception unused) {
                    }
                    jSONObject = null;
                }
                si30 si30Var4 = si30.a;
                si30.c(d6e.l("Calculated canvas: ", iMax, iMax2, "x"), null, 1, 2);
                pair = new Pair(Integer.valueOf(iMax), Integer.valueOf(iMax2));
            } else {
                si30.c(d6e.l("Provided canvas: ", iMax, iMax2, "x"), null, 1, 2);
                pair = new Pair(Integer.valueOf(iMax), Integer.valueOf(iMax2));
            }
            iIntValue = ((Number) pair.b).intValue();
            int iIntValue2 = ((Number) pair.c).intValue();
            if (iIntValue <= 0 || iIntValue2 <= 0) {
                si30.c(d6e.l("[WireframeRenderer] Invalid canvas dimensions: ", iIntValue, iIntValue2, "x"), ezw.ERROR, 0, 4);
                return null;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            this.h = listP;
            this.i = iIntValue;
            this.j = iIntValue2;
            this.k = jCurrentTimeMillis;
            this.l = true;
            objE = this.m.e(listP, fileD, iIntValue, iIntValue2, this);
            if (objE == vo6Var) {
                return vo6Var;
            }
            i = iIntValue2;
            list = listP;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j = this.k;
            i = this.j;
            iIntValue = this.i;
            list = this.h;
            hzg.W(obj);
            jCurrentTimeMillis = j;
            objE = obj;
        }
        List list2 = (List) objE;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        si30 si30Var5 = si30.a;
        StringBuilder sbS = d6e.s(list2.size(), list.size(), "[WireframeRenderer] ----> DONE: ", "/", " images, ⏱️");
        sbS.append(jCurrentTimeMillis2 / 1000);
        si30.c(hza.c(jCurrentTimeMillis2, "s (", "ms)", sbS), null, 0, 6);
        if (list2.isEmpty()) {
            si30.c("[WireframeRenderer] No frames to encode to video", ezw.WARNING, 0, 4);
            return null;
        }
        int i3 = qk30.c;
        qk30Var.getClass();
        pi30 pi30Var2 = pi30.b;
        Activity activityM2 = pi30.m();
        Context applicationContext2 = activityM2 != null ? activityM2.getApplicationContext() : null;
        File file2 = new File(applicationContext2 == null ? null : new File(applicationContext2.getFilesDir(), "sprig/session"), "session.mp4");
        vl30 vl30Var = new vl30(file2, iIntValue, i);
        List listB0 = CollectionsKt.B0(list2, new yj30((byte) 4));
        listB0.getClass();
        if (!listB0.isEmpty()) {
            si30.c(d6e.h(listB0.size(), "[WireframeVideoEncoder] Starting video encoding of ", " images"), null, 0, 6);
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(vl30Var.j)}, 1));
            StringBuilder sbS2 = d6e.s(iIntValue, i, "[WireframeVideoEncoder] Source: ", "x", ", Encode: ");
            int i4 = vl30Var.h;
            int i5 = vl30Var.i;
            h18.o(i4, i5, "x", " (scale: ", sbS2);
            si30.c(u.p(sbS2, str, ")"), null, 0, 6);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            try {
                try {
                    vl30Var.d();
                    vl30Var.b = new MediaMuxer(file2.getAbsolutePath(), 0);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inMutable = false;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    int i6 = 0;
                    for (Object obj2 : listB0) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            iz4.p();
                            throw null;
                        }
                        File file3 = (File) obj2;
                        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file3.getAbsolutePath(), options);
                        if (bitmapDecodeFile != null) {
                            if (bitmapDecodeFile.getWidth() != i4 || bitmapDecodeFile.getHeight() != i5) {
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, i4, i5, true);
                                if (bitmapCreateScaledBitmap != bitmapDecodeFile) {
                                    bitmapDecodeFile.recycle();
                                }
                                bitmapDecodeFile = bitmapCreateScaledBitmap;
                            }
                            bitmapDecodeFile.getClass();
                            vl30Var.a(bitmapDecodeFile);
                            bitmapDecodeFile.recycle();
                        } else {
                            si30 si30Var6 = si30.a;
                            si30.c("[WireframeVideoEncoder] Failed to decode: " + file3.getName(), ezw.WARNING, 0, 4);
                        }
                        i6 = i7;
                    }
                    vl30Var.c(true);
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                    long size = jCurrentTimeMillis4 / ((long) listB0.size());
                    si30 si30Var7 = si30.a;
                    si30.c("[WireframeVideoEncoder] ----> DONE: " + file2.getName() + " (" + file2.length() + " bytes), " + listB0.size() + " frames, ⏱️" + (jCurrentTimeMillis4 / 1000) + "s (" + jCurrentTimeMillis4 + "ms) " + size + "ms/frame", null, 0, 6);
                    vl30Var.e();
                } catch (Throwable th) {
                    vl30Var.e();
                    throw th;
                }
            } catch (Exception e) {
                si30 si30Var8 = si30.a;
                si30.c("[WireframeVideoEncoder] Encoding failed: " + e.getMessage(), ezw.ERROR, 0, 4);
                if (!file2.delete()) {
                    si30.c("[WireframeVideoEncoder] Failed to delete partial output file: " + file2.getName(), ezw.WARNING, 0, 4);
                }
                vl30Var.e();
                file2 = null;
            }
            if (file2 != null) {
                qk30.p();
                it = list.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
                si30 si30Var9 = si30.a;
                si30.c(d6e.h(list.size(), "[WireframeRenderer] Cleaned up ", " JSON file(s)"), null, 0, 6);
                si30Var9.a(new SprigEvent(EventName.REPLAY_RENDERING_COMPLETED, null));
            } else {
                si30.c("[WireframeRenderer] Video encoding failed. No file returned from encoder.", ezw.ERROR, 0, 4);
            }
            return file2;
        }
        si30.c("[WireframeVideoEncoder] No image files to encode", ezw.ERROR, 0, 4);
        file2 = null;
        if (file2 != null) {
            qk30.p();
            it = list.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
            si30 si30Var10 = si30.a;
            si30.c(d6e.h(list.size(), "[WireframeRenderer] Cleaned up ", " JSON file(s)"), null, 0, 6);
            si30Var10.a(new SprigEvent(EventName.REPLAY_RENDERING_COMPLETED, null));
        } else {
            si30.c("[WireframeRenderer] Video encoding failed. No file returned from encoder.", ezw.ERROR, 0, 4);
        }
        return file2;
    }
}
