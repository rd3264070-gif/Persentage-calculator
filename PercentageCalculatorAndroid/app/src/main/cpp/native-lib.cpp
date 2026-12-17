#include <jni.h>

extern "C"
JNIEXPORT jdouble JNICALL
Java_com_example_percentagecalculator_MainActivity_calculatePercentage(
        JNIEnv*, jobject, jdouble obtained, jdouble maximum) {
    if (maximum <= 0.0) return 0.0;
    return (obtained / maximum) * 100.0;
}
