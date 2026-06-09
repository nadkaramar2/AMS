import { SafeAreaView, StyleSheet, Text, View } from 'react-native'
import React from 'react'

const ResponsiveScreen2 = () => {
    const Header = () => {
        return (
            <View style={[styles.header]}>
                <Text style={styles.textHeading}>App Header </Text>

            </View>
        )
    };

    const Boxes = () => {
        return (
            <View style={styles.boxContainer}>
                <View style={styles.box}>
                    <View style={styles.inner}>
                        <Text>Box 1</Text>

                    </View>

                </View>
                <View style={styles.box}>
                    <View style={styles.inner}>
                        <Text>Box 2</Text>

                    </View>

                </View>
                <View style={styles.box}>
                    <View style={styles.inner}>
                        <Text>Box 3</Text>

                    </View>

                </View>
                <View style={styles.box}>
                    <View style={styles.inner}>
                        <Text>Box 4</Text>

                    </View>

                </View>


            </View>
        )
    };
    
    const Footer = () => {
        return (
            <View style={styles.header}>
                <Text style={styles.textHeading}>App Footer </Text>

            </View>
        )
    };


    return (
        <SafeAreaView style={styles.container}>
            <Header />
            <Boxes />
            <Footer />
           

        </SafeAreaView>
    )
}

export default ResponsiveScreen2

const styles = StyleSheet.create({
    container: {
        flex: 1
    },
    header: {
        width: '100%',
        height: '10%',
        backgroundColor: 'silver',
        alignItems: 'center',
        justifyContent: 'center'

    },
    boxContainer: {
        width: '100%',
        height: '80%',
     //   backgroundColor: 'green',
        flexDirection: 'column',
        flexWrap: 'wrap',
        padding: 5

    },
    box: {
        width: '100%',
        height: '25%',
      //  backgroundColor: 'red',
        padding: 5
    },
    inner: {
        flex: 1,
        backgroundColor: 'silver',
        alignItems: 'center',
        justifyContent: 'center'
    },
    ////text heading
    textHeading:{
        fontSize:18,
        fontWeight: 'bold'
        

    }

})