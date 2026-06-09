import { StyleSheet, Dimensions } from 'react-native';

const { width, height } = Dimensions.get('window');



const StyleUtils = StyleSheet.create({
    brvImg: {
        position: 'absolute',
        height: height,
        width: width,
        marginBottom: -10,
        marginStart: 10
    },
    box: {
        backgroundColor: 'rgba(248,175,166,0.1)',
        height: "100%",
        width: "100%"
    },

    topContainer: {
        height: 40,
        justifyContent: 'center',
        alignItems: 'center'
    },
    middleContainer: {
        backgroundColor: 'rgba(248,175,166,0)',
        flex: 0.99,
        flexDirection: 'column'
    },





});

export { StyleUtils }