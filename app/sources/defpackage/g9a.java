package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g9a extends o41 {
    public final TextView l;
    public final a9a m;
    public boolean n = true;

    public g9a(TextView textView) {
        this.l = textView;
        this.m = new a9a(textView);
    }

    @Override // defpackage.o41
    public final boolean L() {
        return this.n;
    }

    @Override // defpackage.o41
    public final void V(boolean z) {
        if (z) {
            TextView textView = this.l;
            textView.setTransformationMethod(j0(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.o41
    public final void W(boolean z) {
        this.n = z;
        TextView textView = this.l;
        textView.setTransformationMethod(j0(textView.getTransformationMethod()));
        textView.setFilters(z(textView.getFilters()));
    }

    @Override // defpackage.o41
    public final TransformationMethod j0(TransformationMethod transformationMethod) {
        if (this.n) {
            return ((transformationMethod instanceof k9a) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new k9a(transformationMethod);
        }
        return transformationMethod instanceof k9a ? ((k9a) transformationMethod).b : transformationMethod;
    }

    @Override // defpackage.o41
    public final InputFilter[] z(InputFilter[] inputFilterArr) {
        if (!this.n) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof a9a) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            a9a a9aVar = this.m;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = a9aVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == a9aVar) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
