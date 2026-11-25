package com.mapbox.common;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface PersistentStorageInterface {
    Expected<PersistentStorageError, PersistentStorageData> get(String str);

    Expected<PersistentStorageError, List<PersistentStorageData>> getAll();

    Expected<PersistentStorageError, List<PersistentStorageData>> getMulti(List<String> list);

    Expected<PersistentStorageError, Long> getStorageSize();

    Expected<PersistentStorageError, Date> put(String str, DataRef dataRef);

    Expected<PersistentStorageError, Date> putMulti(List<PersistentStorageKeyValue> list);

    Expected<PersistentStorageError, None> remove(String str);

    Expected<PersistentStorageError, Long> removeAll();

    Expected<PersistentStorageError, Long> removeMulti(List<String> list, boolean z);

    Expected<PersistentStorageError, None> shrinkToFit();
}
