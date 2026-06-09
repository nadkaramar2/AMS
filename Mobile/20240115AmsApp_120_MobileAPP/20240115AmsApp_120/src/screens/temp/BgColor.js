import { StyleSheet, Text, View, SafeAreaView, Pressable, Image } from 'react-native'
import React, { useState } from 'react'
import Input from '../../components/Input';
import DropDown from '../../components/DropDown';
import DateSelecter from '../../components/DateSelecter';
import { getToday } from 'react-native-modern-datepicker';
import COLORS from '../../constants/colors';

const BgColor = () => {
    const [selectStartDate, setSelectStartDate] = useState("");
    const [selectEndDate, setSelectEndDate] = useState(getToday);

    const [inputs, setInputs] = useState({

        gender: '',

    });
    const [errors, setErrors] = useState({});

    const handleOnchange = (text, input) => {

        setInputs(prevState => ({ ...prevState, [input]: text }));



    };
    const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
    };
    const Header = () => {
        return (
            <View style={styles.header}>
                <Text style={styles.textHeading}>Application</Text>
            </View>
        )

    };

    const Boxes = () => {
        return (
            <View style={styles.boxes}>
                <View style={styles.box}>

                 
                    <Input label={"Amount"} />

                    <DropDown
                        label={"Interest Type*"}
                        //placeholder="Select Acc Type"
                        data={InterestTypeData}
                        // value={accNameValue}
                        labelField="label"
                        valueField="value"
                    // error={errors.accNameLable}
                    // onChange={text => handleOnchange(text, 'accNameLable')}
                    // onFocus={() => handleError(null, 'accNameLable')}

                    />
                    <Input label={"Interest Rate"} />
                    <DateSelecter

                        onSelectedChange={date => setSelectStartDate(date)}
                        // onFocus={() => handleError(null, 'selectStartDate')}
                        // onPressCancel={() => {
                        //     cancelDatePicker();
                        // }}
                        label={'Start Date*'}
                        date={selectStartDate}
                    // error={errors.selectStartDate}




                    />
                    <DateSelecter

                        onSelectedChange={date => setSelectStartDate(date)}
                        // onFocus={() => handleError(null, 'selectStartDate')}
                        // onPressCancel={() => {
                        //     cancelDatePicker();
                        // }}
                        label={'TO Date*'}
                        date={selectEndDate}
                    // error={errors.selectStartDate}




                    />
                    <View style={{ flexDirection: 'row', height: '8%', justifyContent: 'space-between' }}>
                        <View style={{
                            backgroundColor: '#68d391', width: '40%',
                            borderRadius: 30, justifyContent: 'center', alignItems: 'center'
                        }}>
                            <Text style={{ fontSize: 18, fontWeight: '400', color: 'white' }}>
                                Clear
                            </Text>
                        </View>
                        <View style={{
                            backgroundColor: '#68d391', width: '40%',
                            borderRadius: 30, justifyContent: 'center', alignItems: 'center'
                        }}>
                            <Text style={{ fontSize: 18, fontWeight: '400', color: 'white' }}>
                                Calculate
                            </Text>
                        </View>

                    </View>

                </View>

            </View>
        )

    };
    const InterestTypeData = [
        { label: 'IR1' },
        { label: 'iR2' }


    ];
    return (
        <SafeAreaView style={styles.container}>
            <Header />
            <Boxes />
        </SafeAreaView>
    )
}

export default BgColor

const styles = StyleSheet.create({
    container: {
        flex: 1

    },
    header: {
        width: "100%",
        height: "5%",
        backgroundColor: '#68d391',
        alignItems: 'center',
        justifyContent: 'center',
        padding: 5

    },
    boxes: {
        width: "100%",
        height: "95%",
        backgroundColor: '#f0fff4',
        alignItems: 'center',
        justifyContent: 'center',
        padding: 5

    },
    textHeading: {
        fontSize: 24,
        color: 'white'

    },
    box: {
        // width: "100%",
        // height: "100%",
        flex: 1,
        padding: 5

    },
    code1: {
        width: 15,
        height: 15,
        borderRadius: 25,
        //  borderWidth:1,
        backgroundColor: COLORS.white
    },
    code2: {
        width: 15,
        height: 15,
        borderRadius: 25,
        borderWidth: 1,
        backgroundColor: '#68d391',
    }

})