import http from "@/utils/http.js";


export const getDeviceParamI = () => {
  return http.get("/deviceparam");
};

// export const addDeviceInfoI = (deviceInfoData) => {
//   return http.post("/deviceinfo", deviceInfoData);
// };

// export const updateDeviceInfoI = (deviceInfoData) => {
//   return http.put("/deviceinfo", deviceInfoData);
// };

// export const deleteDeviceInfoI = (deviceid) => {
//   console.log(deviceid);
//   return http.delete("/deviceinfo/" + deviceid);
// };
