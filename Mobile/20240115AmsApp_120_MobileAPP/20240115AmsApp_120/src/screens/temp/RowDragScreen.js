

import React, { useState } from 'react';
import { View, Text, SafeAreaView, TouchableOpacity, Pressable,Image,Dimensions } from 'react-native';
import { DataTable } from 'react-native-paper';
import DraggableFlatList from 'react-native-draggable-flatlist';
import Icon from 'react-native-vector-icons/MaterialCommunityIcons'
import COLORS from '../../constants/colors';
import Button from '../../components/Button';
const { width, height } = Dimensions.get('window');



const RowDragScreen = () => {
 
  const [data,setData] = useState([
    { key: "1", accType: "PPD", accNo: "1000000541USD", currentPriority: "1" },
    { key: "2", accType: "PPD", accNo: "1000000541AUD", currentPriority: "2" },
    { key: "3", accType: "PPD", accNo: "1000000541CNY", currentPriority: "3" },
    { key: "4", accType: "PPD", accNo: "1000000541HKD", currentPriority: "4" },
    { key: "5", accType: "PPD", accNo: "1000000541JPY", currentPriority: "5" },
    // { key: "6", accType: "AGT", accNo: "1000000542USD", currentPriority: "6" },
    // { key: "7", accType: "AGT", accNo: "1000000542CNY", currentPriority: "7" },
    // { key: "8", accType: "AGT", accNo: "1000000542HKD", currentPriority: "9" },
    // { key: "10", accType: "AGT", accNo: "1000000542AUD", currentPriority: "10" },
    // { key: "11", accType: "PPD", accNo: "1000000541JPY", currentPriority: "11" },
    // { key: "12", accType: "PPD", accNo: "1000000541JPY", currentPriority: "12" },
    // { key: "13", accType: "PPD", accNo: "1000000541JPY", currentPriority: "13" },
    // { key: "14", accType: "PPD", accNo: "1000000541JPY", currentPriority: "14" },
    // { key: "15", accType: "PPD", accNo: "1000000541JPY", currentPriority: "15" },
    // { key: "16", accType: "PPD", accNo: "1000000541JPY", currentPriority: "16" },
    // { key: "17", accType: "PPD", accNo: "1000000541JPY", currentPriority: "17" },
    // { key: "18", accType: "PPD", accNo: "1000000541JPY", currentPriority: "18" },
    // { key: "19", accType: "PPD", accNo: "1000000541JPY", currentPriority: "19" },
    // { key: "20", accType: "PPD", accNo: "1000000541JPY", currentPriority: "20" },


  ]);

  const renderItem = ({ item, drag }) => (

    <DataTable.Row onLongPress={drag}>
       <DataTable.Title style={{ flex: 1 }} numberOfLines={2}> <Icon
          name={"menu"}
          style={{ color: COLORS.dark1, fontSize: 22, marginRight: 10 }}
        /> </DataTable.Title>
      <DataTable.Cell style={{ flex: 1 }}>{item.accType} </DataTable.Cell>
      <DataTable.Cell style={{ flex: 3 }}>{item.accNo}</DataTable.Cell>
      <DataTable.Cell style={{ flex: 1 }} >{item.currentPriority}</DataTable.Cell>
    </DataTable.Row>
    
  );

  const updateData=()=>{
    console.log(data);
  };
  return (





    <>
      <DataTable>
        <DataTable.Header>
        <DataTable.Title style={{ flex: 1 }} numberOfLines={2}> Reorder </DataTable.Title>
       
          <DataTable.Title style={{ flex: 1 }} numberOfLines={2}>Account   Type  </DataTable.Title>
          <DataTable.Title style={{ flex: 3, justifyContent: 'flex-start' }} numberOfLines={2}>Account Number</DataTable.Title>
          <DataTable.Title style={{ flex: 1 }} numberOfLines={2}>Current Priority</DataTable.Title>
        </DataTable.Header>
      </DataTable>
      <DraggableFlatList
        style={{height:height-200}}
        data={data}
          renderItem={renderItem}
          keyExtractor={(item) => item.key}
          onDragEnd={({ data }) => 
          {
            //console.log(data)
          setData(data);}}
      />
      <Button title={"update"} onPress={updateData}/>
    </>


  );
};


export default RowDragScreen;
