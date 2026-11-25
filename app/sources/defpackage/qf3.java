package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qf3 extends lwx implements Function2 {
    public final /* synthetic */ Bitmap h;
    public final /* synthetic */ Context i;
    public final /* synthetic */ float j;
    public final /* synthetic */ int k;
    public final /* synthetic */ uhl l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf3(Bitmap bitmap, Context context, float f, int i, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.h = bitmap;
        this.i = context;
        this.j = f;
        this.k = i;
        this.l = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new qf3(this.h, this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((qf3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        int i;
        float fFloatValue;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        l61 l61Var = null;
        Bitmap bitmapCopy = this.h;
        if (bitmapCopy != null) {
            int i2 = this.k;
            if (i2 > 0) {
                int i3 = i2 * 2;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth() + i3, bitmapCopy.getHeight() + i3, Bitmap.Config.ARGB_8888);
                float f = i2;
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCopy, f, f, (Paint) null);
                bitmapCopy = bitmapCreateBitmap;
            }
            if (bitmapCopy != null) {
                Context context = this.i;
                context.getClass();
                float f2 = this.j;
                if (f2 > 0.0f && (i = (int) (f2 / 25.0f)) >= 0) {
                    int i4 = 0;
                    while (true) {
                        if (i4 == i) {
                            float fAbs = Math.abs(f2 - (i * 25.0f));
                            Float fValueOf = Float.valueOf(fAbs);
                            if (fAbs <= 0.0f) {
                                fValueOf = null;
                            }
                            if (fValueOf != null) {
                                fFloatValue = fValueOf.floatValue();
                            } else {
                                fFloatValue = 25.0f;
                            }
                        } else {
                            fFloatValue = 25.0f;
                        }
                        bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, false);
                        bitmapCopy.getClass();
                        RenderScript renderScriptCreate = RenderScript.create(context);
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCopy);
                        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        scriptIntrinsicBlurCreate.setRadius(fFloatValue);
                        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                        allocationCreateTyped.copyTo(bitmapCopy);
                        allocationCreateFromBitmap.destroy();
                        allocationCreateTyped.destroy();
                        scriptIntrinsicBlurCreate.destroy();
                        renderScriptCreate.destroy();
                        if (i4 == i) {
                            break;
                        }
                        i4++;
                    }
                }
                l61Var = new l61(bitmapCopy);
            }
        }
        this.l.setValue(l61Var);
        return Unit.a;
    }
}
