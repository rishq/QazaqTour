package com.mapbox.bindgen;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
class JniGlobalRegistry {
    private static final int SHARD_BITS = 8;
    private static final int SHARD_COUNT = 256;
    private static final long SHARD_MASK = 255;
    private static final HashMap<Long, ObjectReferences>[] storageShards;

    static {
        HashMap<Long, ObjectReferences>[] mapArr = new HashMap[256];
        for (int i = 0; i < 256; i++) {
            mapArr[i] = new HashMap<>();
        }
        storageShards = mapArr;
    }

    public static native void activate();

    public static native void deactivate();

    public static void delete(long j, int i) {
        HashMap<Long, ObjectReferences> mapStorageShardFor = storageShardFor(j);
        synchronized (mapStorageShardFor) {
            try {
                ObjectReferences objectReferences = mapStorageShardFor.get(Long.valueOf(j));
                if (objectReferences == null) {
                    return;
                }
                objectReferences.delete(i);
                if (objectReferences.getReferenceCount() == 0) {
                    mapStorageShardFor.remove(Long.valueOf(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Object get(long j, int i) {
        HashMap<Long, ObjectReferences> mapStorageShardFor = storageShardFor(j);
        synchronized (mapStorageShardFor) {
            try {
                ObjectReferences objectReferences = mapStorageShardFor.get(Long.valueOf(j));
                if (objectReferences == null) {
                    return null;
                }
                Object obj = objectReferences.get(i);
                if (!(obj instanceof WeakReference)) {
                    return obj;
                }
                return ((WeakReference) obj).get();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int[] getShardUtilization() {
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = storageShards[i].size();
        }
        return iArr;
    }

    private static int newReference(long j, Object obj) {
        HashMap<Long, ObjectReferences> mapStorageShardFor = storageShardFor(j);
        synchronized (mapStorageShardFor) {
            try {
                ObjectReferences objectReferences = mapStorageShardFor.get(Long.valueOf(j));
                if (objectReferences != null) {
                    return objectReferences.addAdditional(obj);
                }
                mapStorageShardFor.put(Long.valueOf(j), new ObjectReferences(obj));
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int newStrongReference(long j, Object obj) {
        if (obj != null) {
            return newReference(j, obj);
        }
        return -1;
    }

    public static int newWeakReference(long j, Object obj) {
        if (obj != null) {
            return newReference(j, new WeakReference(obj));
        }
        return -1;
    }

    private static HashMap<Long, ObjectReferences> storageShardFor(long j) {
        return storageShards[(int) ((j >> 8) & SHARD_MASK)];
    }
}
